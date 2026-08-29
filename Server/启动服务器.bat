@echo off
cd /d "%~dp0"
java -cp "../lib/mysql-connector-j-9.4.0.jar;bin" net.TCPServer
pause
