import mysql.connector


def init():
    global conn
    conn = mysql.connector.connect(
        host="120.25.125.227",
        user="yanmeng",
        password="yanmeng",
        database="yanmeng"
    )