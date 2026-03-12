@REM Maven Wrapper startup batch script
@REM ----------------------------------------------------------------------------
@setlocal
@set MAVEN_PROJECTBASEDIR=%~dp0
@set WRAPPER_JAR="%MAVEN_PROJECTBASEDIR%.mvn\wrapper\maven-wrapper.jar"
@set WRAPPER_PROPERTIES="%MAVEN_PROJECTBASEDIR%.mvn\wrapper\maven-wrapper.properties"

@FOR /F "usebackq tokens=1,2 delims==" %%A IN (%WRAPPER_PROPERTIES%) DO @(
    IF "%%A"=="distributionUrl" SET MAVEN_DIST_URL=%%B
)

@IF NOT EXIST "%MAVEN_PROJECTBASEDIR%.mvn\wrapper\maven-wrapper.jar" (
    echo Downloading Maven Wrapper...
    powershell -Command "Invoke-WebRequest -Uri 'https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.3.2/maven-wrapper-3.3.2.jar' -OutFile '%MAVEN_PROJECTBASEDIR%.mvn\wrapper\maven-wrapper.jar'"
)

@SET JAVA_EXE=java
@WHERE java >nul 2>nul
@IF %ERRORLEVEL% NEQ 0 (
    @echo Java not found in PATH. Please install Java or set JAVA_HOME.
    @exit /b 1
)

%JAVA_EXE% -jar %WRAPPER_JAR% %*
