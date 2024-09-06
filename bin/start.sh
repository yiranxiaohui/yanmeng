#!/bin/bash
cd /opt/yanmeng || exit
git pull
mvn clean package
java -jar ./bin/yanmeng-api-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
