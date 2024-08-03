import sys
import json
import pandas as pd
import numpy as np
from scipy.stats import zscore
from sklearn.ensemble import RandomForestRegressor
from sklearn.model_selection import train_test_split


def clean_rank(rank):
    if isinstance(rank, int):
        return rank
    if pd.isnull(rank):
        return -1
    if '-' in rank or '–' in rank:
        delim = '-' if '-' in rank else '–'
        low, high = rank.split(delim)
        return (int(low) + int(high)) // 2
    elif '+' in rank:
        return int(rank.replace('+', ''))
    else:
        return int(rank)


def predict_scores(path, school_name, special_name):
    data_path = path
    data = pd.read_json(data_path)

    target_school = data[data['school_name'] == school_name].iloc[0]
    type_name = target_school['type_name']
    is_985 = target_school['is_985']
    is_211 = target_school['is_211']
    target_rank = clean_rank(target_school['comprehensive_rank'])

    score_columns = ['politics', 'english', 'special_one', 'special_two', 'total']
    for col in score_columns:
        if col in data.columns:
            median_value = data[col].median()
            data[col] = np.where(np.abs(zscore(data[col].fillna(median_value))) > 3, median_value, data[col])

    data['comprehensive_rank'] = data['comprehensive_rank'].apply(clean_rank)
    numeric_data = data.select_dtypes(include=[np.number])
    correlations = numeric_data.corr()['total']
    selected_columns = correlations[correlations.abs() > 0.3].index.tolist()
    data['rank_interaction'] = data['world_rank'] * data['comprehensive_rank']

    rank_ranges = [5, 10, 20, 30, 40, 50, 100]
    for rank_range in rank_ranges:
        similar_institutions = data[
            (data['type_name'] == type_name) &
            (data['is_985'] == is_985) &
            (data['is_211'] == is_211) &
            (abs(data['comprehensive_rank'] - target_rank) <= rank_range) &
            (data['special_name'] == special_name)
            ]

        columns_to_drop = ['degree_type_name', 'school_id', 'image_url', 'school_site', 'school_phone', 'school_email',
                           'intro', 'special_code']
        data_filtered = similar_institutions.drop(columns=columns_to_drop)
        data_filtered = data_filtered[selected_columns]

        if len(data_filtered) >= 5:
            X = data_filtered.drop(columns=['total'])  # drop total column
            y_total = data_filtered['total']

            subject_columns = [col for col in score_columns if col in data_filtered.columns]
            y_subjects = data_filtered[subject_columns]

            model_total = RandomForestRegressor(n_estimators=100, random_state=42)
            model_total.fit(X, y_total)

            X_pred = pd.DataFrame([X.iloc[0]], columns=X.columns)  # convert to DataFrame with column names
            predicted_total_score = model_total.predict(X_pred)[0]  # predict total score

            subject_models = {}
            for col in subject_columns:
                model_subject = RandomForestRegressor(n_estimators=100, random_state=42)
                model_subject.fit(X, y_subjects[col])
                subject_models[col] = model_subject

            predicted_subject_scores = {}
            for col in subject_columns:
                predicted_subject_scores[col] = subject_models[col].predict(X_pred)[0]
                
            return json.dumps(predicted_subject_scores)#解释成json格式


if __name__ == "__main__":
    if len(sys.argv) > 3:
        output = predict_scores(sys.argv[1],sys.argv[2],sys.argv[3])
        print(output)
    else:
       print("Usage: python script.py data <school_name> <special_name>")
