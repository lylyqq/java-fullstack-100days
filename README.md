# java-fullstack-100days

> 李不为 · 全栈转型公开仓库 ｜ 起始 2026-12-21 ｜ 定位：**5 年前端 + Java 后端能力的全栈工程师**

## 这个仓库是什么

把「我会」变成「你看」——过去 5 年的能力全在内网，这个仓库是对外唯一能点进去看的证据。
每月一个公开产出物，**每周必 push**，提交记录本身就是履历。

三条铁律：
1. **AI 生成，自己验证**：每个 AI 生成的文件必须能逐行讲清楚，讲不清就删掉重写。
2. **先跑通，再完美**：能跑 > 能讲 > 能优化。
3. **每周必 push**：哪怕只改了一行。

## 环境（已确认 2026-12-20）

| 工具 | 状态 | 位置 / 版本 |
|---|---|---|
| JDK | ✅ | 21 LTS，`D:\Program Files\Java\jdk-21` |
| IntelliJ IDEA | ✅ | 2023.2.5（自带 Maven 3，无需单独装） |
| Maven | ✅ | IDEA 内置：`plugins/maven/lib/maven3` |
| Git | ✅ | 2.55.0 |
| Node | ✅ | v22.23.4（第 3 周前后端联调用） |
| MySQL 8 | ⬜ | 第 3 周（01/04）再装 |
| Docker Desktop | ⬜ | 第 4 周（01/11）再装 |

> Maven 镜像配置见 `settings.xml`，放到 `C:\Users\24428\.m2\settings.xml`，否则拉依赖会慢到怀疑人生。

## 12 个月进度表

| 月 | 主题 | 产出物 | 状态 |
|---|---|---|---|
| 1 | 环境 + Java 够用 + Spring Boot 起步 | 公网可访问的 CRUD API + 3 篇笔记 | 🔄 进行中 |
| 2 | 业务建模与事务 | 登录鉴权 + 事务 + 幂等模块 | ⬜ |
| 3 | 数据层深化 | Redis 缓存 + 慢 SQL 优化记录 | ⬜ |
| 4 | 部署与排障 | Docker Compose + CI/CD + 日志链路 | ⬜ |
| 5 | 第一个完整系统 | 需求→表→接口→前端→部署全流程 | ⬜ |
| 6 | 真实业务练手 ★ | 在公司承接真实 Java 需求 | ⬜ |
| 7 | 大模型接入 | 大模型 API + Prompt 工程 Demo | ⬜ |
| 8 | RAG 应用 | 文档问答系统 | ⬜ |
| 9 | Agent 工程化 | Tool Calling + 多轮上下文 + 人工确认 | ⬜ |
| 10 | 内部转岗铺垫 ★ | 给领导的全栈交付方案 | ⬜ |
| 11 | 简历 + 试水 | 按 JD 语言重写的简历 + 投 3 家 | ⬜ |
| 12 | 谈价 / 转岗 | 拿 offer 或内部转岗结果 | ⬜ |

详细月计划见工作区 `全栈转型-12个月计划.md`。

## 目录说明

```
java-fullstack-100days/
├── README.md                 本文件
├── settings.xml              Maven 阿里云镜像（复制到 ~/.m2/）
├── .gitignore
├── notes/                    每周笔记：AI 生成代码复盘、踩坑、概念
│   └── template-ai-review.md
└── hello-springboot/         第 1 周：第一个 Spring Boot 接口
    └── src/main/java/com/example/hello/
        ├── HelloApplication.java
        └── controller/HelloController.java
```

## 第 1 周怎么跑起来（12/21–12/27）

1. IDEA 打开 `hello-springboot` 文件夹（File → Open，选这个子目录，不是仓库根目录）。
2. 等 IDEA 自动识别 Maven 项目、下载依赖（配了镜像的话 1–2 分钟）。
3. 跑 `HelloApplication.main()`，控制台看到 `Tomcat started on port 8080`。
4. 浏览器打开 `http://localhost:8080/hello`，看到 JSON 返回即成功。
5. `git add . && git commit -m "day5: first spring boot endpoint"` → 第一次提交。
6. 在 `notes/` 写一篇复盘：AI 生成的代码里，我改了什么、为什么。

> 第 1 周不要碰数据库、不要碰前端。**只把 `/hello` 跑通 + push 一次**，就算完成。

## 月度验收标准

别人点开一个链接，能调用你写的接口，能看到你的 GitHub 仓库——三样缺一不算完成。
