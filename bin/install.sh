#!/bin/bash
apt update
apt install -y systemd
cd /opt/yanmeng || exit
cp bin/lib/yanmeng.service /etc/systemd/system/yanmeng.service
cp bin/lib/yanmeng-py.service /etc/systemd/system/yanmeng-py.service