@echo off
setlocal

set "PROJECT_DIR=%~dp0"
set "JAVA_HOME=%JAVA_HOME%"
if not defined JAVA_HOME set "JAVA_HOME=D:\java"

set "CATALINA_HOME=%PROJECT_DIR%tools\apache-tomcat-9.0.115"
set "CATALINA_BASE=%CATALINA_HOME%"

if not exist "%JAVA_HOME%\bin\java.exe" (
    echo JAVA_HOME khong hop le: %JAVA_HOME%
    exit /b 1
)

call "%PROJECT_DIR%sync-tomcat.bat"
if errorlevel 1 exit /b 1

call "%CATALINA_HOME%\bin\startup.bat"
if errorlevel 1 exit /b 1

echo Tomcat started: http://localhost:8081/BCCK_JAVANC_NETGAMER
