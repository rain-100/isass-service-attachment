# 危险化学品监测预警系统

- isass-service-attachment

## 配置说明

- 为提供统一标准的部署包，简化现场运维部署工作，代码里的配置文件，有关 ip 的配置，请统一写 127.0.0.1，不要把开发测试的环境写到代码中。

## 开发环境首次启动准备工作

###  idea 设置的 vm 参数
``` 
-Xms512M
-Xmx2048M
-XX:MetaspaceSize=512M
-XX:MaxMetaspaceSize=2048M
-Dspring.profiles.active=dev-yourname
-Dstart.microservice.enabled=true
-DWRITE_LOG_TO_FILE=false
-Dspring.cloud.nacos.discovery.enabled=true
-Dspring.cloud.nacos.discovery.server-addr=http://ip:port
-Dspring.cloud.nacos.config.enabled=true
-Dspring.cloud.nacos.config.serverAddr=http://ip:port
```

### 启动

- 运行 `isass-service-attachment-service/src/main/java/vip/isass/attachment/AttachmentApp.java` 即可

### 打开 knife4j 接口文档

- 程序启动后，浏览器输入 `ip:port/doc.html` 或 `ip:port/attachment-service/doc.html` 即可打开 api 接口文档

### 打包部署

- 执行父项目 `isass-service-attachment` 的 maven package, 然后在 `isass-service-attachment-service` 的 `target` 目录下有 `isass-service-attachment-service-bin.tar.gz`，此压缩包可以给到项目部署。压缩包里包含启动脚本 run.sh
