# 智研帮——基于大数据与LLM大模型的考研互助平台

#### 介绍

#### 软件架构
软件架构说明


#### 目录含义

1. yanmeng-ui 是APP端的前端代码
2. yanmeng-admin 是后台管理端的前端代码
3. yanmeng-api 里面是程序的入口
4. yanmeng-common 是公共模块，里面包含对象模型，工具类等
5. yanmeng-security 是作为安全模块，集成security
6. yanmeng-framework 作为业务模块，主要处理业务逻辑



#### 使用说明

1. 后端代码，进入yanmeng-api目录，进入YanmengApplication运行main方法
2. APP代码，进入yanmeng-ui目录，使用yan run dev:h5可以运行h5的代码，使用yan run dev:app即可打包APP
3. 后台管理代码，进入yanmeng-admin目录，使用pnpm run dev即可运行后台管理系统