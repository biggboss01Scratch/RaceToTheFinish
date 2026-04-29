# RaceToTheFinish 简明使用说明

## 1. 项目简介

本项目是一个基于 Spring Boot + Maven 的“模拟夺标游戏位置服务”API 示例，实现了以下功能：

- 创建竞赛，支持指定终点坐标
- 创建团队，支持自定义团队 ID
- 接收成员位置上报，判断是否到达终点
- 查询竞赛终点信息
- 查询竞赛是否结束
- 通过 WebSocket 广播竞赛结束消息
- 提供网页客户端用于测试接口

## 2. 运行程序包

本项目的运行程序包为 Maven 打包后的可执行 JAR：

- `target/RacetotheFinish-0.0.1-SNAPSHOT.jar`

## 3. 环境要求

- JDK 17
- Maven 3.x

## 4. 启动方式

在项目根目录执行：

```powershell
mvn clean package
java -jar target\RacetotheFinish-0.0.1-SNAPSHOT.jar
```

启动成功后，默认访问：

- `http://localhost:8080`

## 5. 网页客户端使用

打开浏览器访问首页后，可以直接在页面中完成以下操作：

1. 创建竞赛
2. 创建团队
3. 上报成员位置
4. 查询终点信息
5. 查询竞赛状态
6. 连接 WebSocket 查看实时通知

页面会把接口返回结果显示在日志区，也会在地图中可视化终点和模拟玩家坐标。

## 6. 接口说明

### 6.1 创建竞赛

- 方法：`POST`
- 地址：`/api/contests`
- 请求体：

```json
{
  "endX": 10,
  "endY": 10
}
```

- 返回：新竞赛 ID

### 6.2 创建团队

- 方法：`POST`
- 地址：`/api/contests/{contestId}/teams`
- 请求体：

```json
{
  "teamId": "team-a"
}
```

- 说明：如果团队 ID 已存在，会返回错误提示

### 6.3 上报位置

- 方法：`POST`
- 地址：`/api/contests/{contestId}/positions`
- 请求体：

```json
{
  "teamId": "team-a",
  "memberId": "member-1",
  "x": 9,
  "y": 10
}
```

- 说明：
  - 成员到达终点的判定标准：与终点距离小于 `2.0`
  - 团队到达终点的判定标准：团队中有 3 位成员到达终点

### 6.4 查询终点信息

- 方法：`GET`
- 地址：`/api/contests/{contestId}/finish`

- 未结束：返回终点坐标
- 已结束：返回“已结束”及夺标团队 ID

### 6.5 查询竞赛状态

- 方法：`GET`
- 地址：`/api/contests/{contestId}/status`

- 未结束：返回“未结束”
- 已结束：返回“已结束”及夺标团队 ID

## 7. WebSocket 通知

当某场竞赛结束时，系统会向以下频道广播消息：

- `/topic/contest/{contestId}`

网页客户端可以连接 `/ws` 后订阅该频道，实时接收竞赛结束通知。

## 8. 设计说明

- 使用内存数据结构保存竞赛和团队信息
- 支持同时管理多个竞赛
- 使用 WebSocket 实现竞赛结束广播
- 使用网页作为客户端程序进行 API 测试

## 9. 提交说明

建议作业提交内容包括：

- 源码包：整个项目源码压缩包
- 运行程序包：`target/RacetotheFinish-0.0.1-SNAPSHOT.jar`
- 简明设计说明：可写入单独文档或本 README
- 简明使用说明：本 README
