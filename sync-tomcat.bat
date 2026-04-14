@echo off
setlocal

set "PROJECT_DIR=%~dp0"
set "APP_NAME=BCCK_JAVANC_NETGAMER"
set "TARGET_APP_DIR=%PROJECT_DIR%tools\apache-tomcat-9.0.115\webapps\%APP_NAME%"
set "TARGET_WAR=%PROJECT_DIR%tools\apache-tomcat-9.0.115\webapps\%APP_NAME%.war"
set "WEBAPP_SRC=%PROJECT_DIR%src\main\webapp"
set "CLASSES_SRC=%PROJECT_DIR%target\classes"
set "LIB_SRC=%PROJECT_DIR%target\BCCK_JAVANC_NETGAMER-1.0-SNAPSHOT\WEB-INF\lib"
set "TARGET_LIB_DIR=%TARGET_APP_DIR%\WEB-INF\lib"
set "M2_REPO=%USERPROFILE%\.m2\repository"

if not exist "%TARGET_APP_DIR%" mkdir "%TARGET_APP_DIR%"
if not exist "%TARGET_APP_DIR%\WEB-INF" mkdir "%TARGET_APP_DIR%\WEB-INF"
if not exist "%TARGET_LIB_DIR%" mkdir "%TARGET_LIB_DIR%"

if exist "%TARGET_WAR%" del /f /q "%TARGET_WAR%"

robocopy "%WEBAPP_SRC%" "%TARGET_APP_DIR%" /E /NFL /NDL /NJH /NJS /NP >nul
if errorlevel 8 (
    echo Khong the dong bo webapp vao Tomcat.
    exit /b 1
)

if exist "%CLASSES_SRC%" (
    robocopy "%CLASSES_SRC%" "%TARGET_APP_DIR%\WEB-INF\classes" /E /NFL /NDL /NJH /NJS /NP >nul
    if errorlevel 8 (
        echo Khong the dong bo class vao Tomcat.
        exit /b 1
    )
)

if exist "%LIB_SRC%" (
    robocopy "%LIB_SRC%" "%TARGET_LIB_DIR%" /E /NFL /NDL /NJH /NJS /NP >nul
    if errorlevel 8 (
        echo Khong the dong bo thu vien vao Tomcat.
        exit /b 1
    )
)

call :copy_if_exists "%M2_REPO%\org\apache\poi\poi\5.2.5\poi-5.2.5.jar" "%TARGET_LIB_DIR%"
call :copy_if_exists "%M2_REPO%\org\apache\poi\poi-ooxml\5.2.5\poi-ooxml-5.2.5.jar" "%TARGET_LIB_DIR%"
call :copy_if_exists "%M2_REPO%\org\apache\poi\poi-ooxml-lite\5.2.5\poi-ooxml-lite-5.2.5.jar" "%TARGET_LIB_DIR%"
call :copy_if_exists "%M2_REPO%\org\apache\xmlbeans\xmlbeans\5.2.0\xmlbeans-5.2.0.jar" "%TARGET_LIB_DIR%"
call :copy_if_exists "%M2_REPO%\org\apache\commons\commons-compress\1.25.0\commons-compress-1.25.0.jar" "%TARGET_LIB_DIR%"
call :copy_if_exists "%M2_REPO%\commons-io\commons-io\2.15.0\commons-io-2.15.0.jar" "%TARGET_LIB_DIR%"
call :copy_if_exists "%M2_REPO%\com\github\virtuald\curvesapi\1.08\curvesapi-1.08.jar" "%TARGET_LIB_DIR%"
call :copy_if_exists "%M2_REPO%\org\apache\logging\log4j\log4j-api\2.21.1\log4j-api-2.21.1.jar" "%TARGET_LIB_DIR%"
call :copy_if_exists "%M2_REPO%\org\apache\commons\commons-collections4\4.4\commons-collections4-4.4.jar" "%TARGET_LIB_DIR%"

echo Da dong bo project vao Tomcat: %TARGET_APP_DIR%
exit /b 0

:copy_if_exists
if exist "%~1" copy /y "%~1" "%~2\" >nul
exit /b 0
