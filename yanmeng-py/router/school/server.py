from fastapi import APIRouter

from router.school.predict import school_predict

app = APIRouter()


@app.get("/predict")
def get_school_predict(school_name: str, special_name: str):
    res = school_predict(school_name, special_name)
    return res
