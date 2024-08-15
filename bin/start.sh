#!/bin/bash
git pull
mvn clean package
date=$(date "+%Y-%m-%d")
rm ./logs/$date.txt
nohub java -jar ./bin/yanmeng-api-0.0.1-SNAPSHOT.jar > ./logs/log.txt &