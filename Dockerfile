#指定基底映像
FROM eclipse-temurin:17-jdk-jammy
#維護者資訊
LABEL maintainer="steven"
#設定容器內的「工作目錄」
WORKDIR /app
#把檔案從主機複製進容器
COPY target/accounts-0.0.1-SNAPSHOT.jar app.jar
#容器啟動時要執行的指令
ENTRYPOINT ["java","-jar","app.jar"]