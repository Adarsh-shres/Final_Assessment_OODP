@echo off
javac -cp "src;C:/Users/user/Downloads/mysql-connector-j-9.5.0/mysql-connector-j-9.5.0.jar" src/com/quiz/main/Main.java src/com/quiz/ui/*.java src/com/quiz/view/*.java src/com/quiz/dao/*.java src/com/quiz/model/*.java
if %errorlevel% neq 0 exit /b %errorlevel%
java -cp "src;C:/Users/user/Downloads/mysql-connector-j-9.5.0/mysql-connector-j-9.5.0.jar" com.quiz.main.Main
pause
