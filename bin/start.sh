#! /bin/bash
cd ..
git pull
mvn clean package
java -jar ./bin/yanmeng-api-0.0.1-SNAPSHOT.jar