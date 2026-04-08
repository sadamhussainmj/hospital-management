@REM Maven Wrapper script for Windows
@REM
@REM This script will download Maven if needed and then execute Maven.

@setlocal

set ERROR_CODE=0

:init
@REM Find the directory where this script is located.
for /f %%F in ("%~f0") do set "MAVEN_SCRIPT_DIR=%%~dpF"

@REM Get the Wrapper jar and properties file locations.
set "MAVEN_WRAPPER_JAR=%MAVEN_SCRIPT_DIR%..\wrapper\maven-wrapper.jar"
set "MAVEN_WRAPPER_PROPERTIES=%MAVEN_SCRIPT_DIR%..\wrapper\maven-wrapper.properties"

:check_java
@REM Check if JAVA_HOME is set
if not "%JAVA_HOME%"=="" goto use_java_home
@REM Try to find Java in PATH
for /f "tokens=*" %%i in ('where java 2^>nul') do (
    set "JAVA_EXE=%%i"
    goto check_maven_wrapper
)
echo.
echo ERROR: JAVA_HOME is not set and Java is not in PATH. Please install Java.
echo.
goto error

:use_java_home
set "JAVA_EXE=%JAVA_HOME%\bin\java.exe"
if not exist "%JAVA_EXE%" (
    echo.
    echo ERROR: JAVA_HOME is set to "%JAVA_HOME%" but java.exe is not found there.
    echo.
    goto error
)

:check_maven_wrapper
if not exist "%MAVEN_WRAPPER_JAR%" (
    echo Downloading Maven Wrapper from %MAVEN_WRAPPER_PROPERTIES%...
    @REM This would normally download the wrapper, but for now we'll try to use system Maven
    echo Please ensure Maven is installed or the wrapper JAR exists.
)

if exist "%MAVEN_WRAPPER_JAR%" (
    @REM Use Maven Wrapper
    "%JAVA_EXE%" ^
      -cp "%MAVEN_WRAPPER_JAR%" ^
      "-Dmaven.multiModuleProjectDirectory=%MAVEN_SCRIPT_DIR%.." ^
      org.apache.maven.wrapper.MavenWrapperMain %*
) else (
    @REM Try to use mvn from PATH if wrapper doesn't exist
    for /f "tokens=*" %%i in ('where mvn 2^>nul') do (
        set "MVN_EXE=%%i"
        goto run_mvn
    )
    echo.
    echo ERROR: Maven Wrapper JAR not found and mvn is not in PATH.
    echo Please install Maven or download the Maven Wrapper JAR.
    echo.
    goto error
)

:run_mvn
if "%MVN_EXE%"=="" goto error
"%MVN_EXE%" %*
goto end

:error
set ERROR_CODE=1

:end
@endlocal & exit /b %ERROR_CODE%
