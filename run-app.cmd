@echo off
REM Simple Maven download and run script for Windows

setlocal enabledelayedexpansion

echo Installing Maven...
echo.

REM Check if Maven is installed
where mvn >nul 2>nul
if %ERRORLEVEL% EQU 0 (
    echo Maven found in PATH, running application...
    call mvn clean spring-boot:run
    exit /b !ERRORLEVEL!
)

REM If Maven not found, try to download it
echo Maven not found. Attempting to download Maven Wrapper...
echo.

REM Create .mvn\wrapper directory if it doesn't exist
if not exist ".mvn\wrapper" mkdir ".mvn\wrapper"

REM Download Maven Wrapper JAR using PowerShell
echo Downloading Maven Wrapper JAR...
powershell -Command "(New-Object System.Net.ServicePointManager).SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072; (New-Object System.Net.WebClient).DownloadFile('https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar', '.mvn\wrapper\maven-wrapper.jar')"

if not exist ".mvn\wrapper\maven-wrapper.jar" (
    echo.
    echo ERROR: Failed to download Maven Wrapper JAR
    echo.
    echo Alternative: Please install Maven manually from https://maven.apache.org/download.cgi
    echo.
    exit /b 1
)

echo Maven Wrapper JAR downloaded successfully!
echo.
echo Running application...
echo.

REM Now find Java and run with Maven Wrapper
for /f "tokens=*" %%i in ('where java 2^>nul') do (
    set "JAVA_EXE=%%i"
    goto found_java
)

echo ERROR: Java not found. Please install Java first.
exit /b 1

:found_java
"%JAVA_EXE%" -cp .mvn\wrapper\maven-wrapper.jar "-Dmaven.multiModuleProjectDirectory=." org.apache.maven.wrapper.MavenWrapperMain clean spring-boot:run

endlocal
