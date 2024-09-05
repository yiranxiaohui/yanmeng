#!/bin/bash
work_dir=/opt/yanmeng
git pull
mvn clean package
touch ./logs/$date.txt
java -jar ./bin/yanmeng-api-0.0.1-SNAPSHOT.jar
