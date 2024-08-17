import string

from predict import predict_scores


def school_predict(school_name: str, special_name: str):
    pr = predict_scores("./school_data.json", school_name, special_name)
    return pr
