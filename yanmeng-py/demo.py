import pandas as pd
from surprise import Dataset, Reader, KNNBasic
from surprise.model_selection import train_test_split

# 假设我们有一些帖子的点赞数据，用户ID为user_id，帖子ID为post_id，点赞为like
data = {
    'user_id': [1, 2, 1, 2, 3],
    'post_id': [101, 101, 102, 103, 102],
    'like': [1, 1, 1, 1, 1]
}

df = pd.DataFrame(data)

# 使用Surprise的Reader类处理数据范围
reader = Reader(rating_scale=(0, 1))

# 加载数据为surprise的Dataset格式
data = Dataset.load_from_df(df[['user_id', 'post_id', 'like']], reader)

# 分割数据为训练集和测试集
trainset, testset = train_test_split(data, test_size=.25)

# 使用基于用户的协同过滤算法
algo = KNNBasic(sim_options={'user_based': True})

# 训练模型
algo.fit(trainset)

# 对测试集进行预测
# predictions = algo.test(testset)
predictions = algo.predict(trainset)

# 打印出预测结果
for pred in predictions:
    print(pred)

