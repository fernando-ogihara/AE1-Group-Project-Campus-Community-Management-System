@echo off
REM compiles and runs without gradle, needs kotlinc
if not exist out mkdir out
kotlinc src\main\kotlin -include-runtime -d out\app.jar && java -jar out\app.jar
