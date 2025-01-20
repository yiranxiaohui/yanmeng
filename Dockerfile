FROM openjdk:17
LABEL authors="admin"

COPY bin/yanmeng.jar /opt/yanmeng/yanmeng.jar

WORKDIR /opt/yanmeng

ENTRYPOINT ["java", "-jar", "yanmeng.jar"]