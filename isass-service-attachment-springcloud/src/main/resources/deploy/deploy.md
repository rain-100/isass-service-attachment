# 部署文档

- 本程序是附件微服务，基于 java 开发。
- 本部署包是标准微服务，不包含其他依赖的微服务
- 本微服务需要注册到 nacos 注册中心，作为整个集群环境的其中一个微服务

## 前置条件

- 已安装 jdk8 或以上

- 已有 mysql5.7 或以上

## 创建数据库

- 首次部署时，在 mysql 实例上创建数据库，用于存储本服务的数据

- 可用 navicat 等数据库工具，或者 sql 创建数据库。提供 sql 如下：

``` sql
CREATE DATABASE attachment DEFAULT CHARACTER SET utf8mb4 DEFAULT COLLATE utf8mb4_general_ci
```

## 拷贝文件

- 在服务器创建文件夹：/opt/attachment-service
- 若服务器已存在部署包，建议备份原部署包
- 将压缩包 isass-service-attachment-springcloud-bin.zip 拷贝到服务器 /opt/attachment-service
- 进入服务器文件夹 cd /opt/attachment-service
- 解压文件 unzip isass-service-attachment-springcloud-bin.zip

## 修改参数

- 首次部署时，根据现场实际情况修改 application.properties 文件的参数。主要是 nacos 的服务器ip、命名空间、分组

```
vi application.properties

spring.cloud.nacos.discovery.server-addr=http://127.0.0.1:8848
spring.cloud.nacos.discovery.namespace=
spring.cloud.nacos.discovery.group=
spring.cloud.nacos.config.serverAddr=http://127.0.0.1:8848
spring.cloud.nacos.config.group=
spring.cloud.nacos.config.namespace=
spring.cloud.nacos.config.shared-configs[0].dataId=application.yaml
spring.cloud.nacos.config.shared-configs[0].group=
spring.cloud.nacos.config.shared-configs[0].refresh=true
spring.cloud.nacos.config.shared-configs[1].dataId=application-${spring.profiles.active:}.yaml
spring.cloud.nacos.config.shared-configs[1].group=
spring.cloud.nacos.config.shared-configs[1].refresh=true
```

## 启动服务

- linux系统 ./start.sh
- windows系统 双击start.bat

## 查看日志

- linux 环境启动服务后，会自动使用 tail 命令打开日志

- 输出以下日志，视为启动成功
``` text
Tomcat started on port(s): 20320 (http) with context path ''
Started attachmentSpringbootApp in 20.82 seconds (JVM running for 21.431)
```

## 停止服务

- linux系统 直接 ps -ef|grep java 找到对应的进程，再 kill 即可
- windows系统 关闭命令行窗口