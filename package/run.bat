@echo off
cd /d "%~dp0"
if not exist out mkdir out
javac --add-modules jdk.httpserver -d out src\Main.java
if errorlevel 1 pause & exit /b 1
java --add-modules jdk.httpserver -cp out Main
pause
