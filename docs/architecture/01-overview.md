# 基于智能推荐的卫生健康系统 — 分布式平台架构总览

## 原始单体 vs 12 微服务

| 维度 | 原始单体 (Spring Boot 2.2.2) | 分布式平台 (Spring Boot 3.2.5) |
|------|-----|------|
| 部署 | 1 个进程 | 12 个微服务 + 1 个 Gateway |
| 数据库 | 单库 springboots3cpm | 每服务独立库 + ShardingSphere 分片 |
| 缓存 | 无 | Caffeine 本地 + Redis Cluster 6 |
| 搜索 | 无 | Elasticsearch 8.13 IK 分词 |
| 推荐 | 无 | ClickHouse MergeTree + 3 聚合 Cron |
| 分布式事务 | 无 | Seata AT (appointment 协调者) |
| 消息队列 | 无 | RocketMQ 5.2 |
| 网关 | 无 | Spring Cloud Gateway + JWT + Sentinel |
| 链路追踪 | 无 | SkyWalking + OpenTelemetry |
| 监控 | 无 | Prometheus + Grafana + Loki |

## 技术栈

- **Java 17** + **Spring Boot 3.2.5** + **Spring Cloud 2023.0.1** + **Spring Cloud Alibaba 2023.0.1.0**
- **MyBatis-Plus 3.5.5** (com.baomidou.mybatisplus.annotation.TableName)
- **MySQL 8** + **ShardingSphere 5.5.1** (medication 4库4表 / appointment 4库16表)
- **Nacos 2.3.2** (注册中心 + 配置中心)
- **Sentinel 1.8.6** (熔断 + 限流)
- **Seata 2.0.0** AT (appointment → doctor → video → payment)
- **RocketMQ 5.2.0** (community/recommendation/payment)
- **Redis Cluster 6** (Redisson 3.27.2 + Gateway ReactiveStringRedisTemplate)
- **Elasticsearch 8.13.0** (视频/医生搜索 IK 分词)
- **ClickHouse 23.8** (推荐引擎 MergeTree)
- **MinIO** (视频/图片存储)
- **Druid 1.2.23** (druid-spring-boot-3-starter)
- **JJWT 0.12.6** (io.jsonwebtoken trio)
- **Knife4j 4.4.0** + **OpenTelemetry** + **Lombok 1.18.32** + **Hutool 5.8.26** + **MapStruct 1.5.5** + **Flyway 10.10.0**

## 12 微服务清单

| # | 服务 | 端口 | 包名 | 核心表 | 说明 |
|---|------|------|------|--------|------|
| 1 | gateway | 8080 | gateway | — | 网关 + JWT + Sentinel + RateLimit |
| 2 | auth | 8081 | auth | users, token | 管理员 + 用户 JWT 双 Token |
| 3 | user | 8082 | user | yonghu | 用户中心 + 等级 + 风险标签 |
| 4 | doctor | 8083 | doctor | yishengxinxi, keshileixing | 医生管理 + Caffeine+Redis 热点缓存 |
| 5 | medication | 8084 | medication | yaopinliebiao, yaopinleixing | 药品 4库4表 ShardingSphere + Seata AT |
| 6 | video | 8085 | video | jiankangshipin, shipinleixing | 健康视频 MinIO + 转码队列 + Seata AT |
| 7 | appointment | 8086 | appointment | zaixianyuyue | **Seata AT 协调者** + 状态机 + 4库16表 |
| 8 | payment | 8087 | payment | pay_record | Alipay/Wechat Mock + T+1 对账 + Seata AT |
| 9 | recommendation | 8088 | recommendation | storeup | ClickHouse MergeTree + 3 聚合 Cron |
| 10 | community | 8089 | community | forum, chat, messages | 论坛 + 聊天 + RocketMQ + WebSocket |
| 11 | content | 8090 | content | news | 健康资讯 + MinIO 图片 |
| 12 | ops | 8091 | ops | — | 健康检查 + 紧急停服 + 回滚 |
