from fastapi import APIRouter

app = APIRouter()

@app.get("/")
def ping():
    return "pong"
