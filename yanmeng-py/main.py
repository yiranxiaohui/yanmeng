import fastapi
import uvicorn

from router.school.server import app as app_school
from router.article.server import app as app_article
from router.ping.server import app as app_ping

app = fastapi.FastAPI()

app.include_router(app_school, prefix="/school", tags=['学校模块'])
app.include_router(app_article, prefix="/article", tags=['文章模块'])
app.include_router(app_ping, prefix="/ping", tags=['PING模块'])

if __name__ == '__main__':
    uvicorn.run(app=app, host="0.0.0.0", port=16800)
