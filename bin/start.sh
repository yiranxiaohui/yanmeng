#!/bin/bash
git pull
mvn clean package
nohub java -jar ./bin/yanmeng-api-0.0.1-SNAPSHOT.jar > ./logs/log.txt &