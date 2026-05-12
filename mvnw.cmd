@REM ----------------------------------------------------------------------------
@REM Licensed to the Apache Software Foundation (ASF)
@REM Maven Wrapper startup batch script
@REM ----------------------------------------------------------------------------
@IF "%__MVNW_ARG0_NAME__%"=="" (SET "MVN_CMD=mvn") ELSE (SET "MVN_CMD=%__MVNW_ARG0_NAME__%")
@SET MAVEN_PROJECTBASEDIR=%~dp0

@IF NOT "%MAVEN_BASEDIR%"=="" GOTO skip_basedir_detection
SET MAVEN_BASEDIR=%MAVEN_PROJECTBASEDIR%
:skip_basedir_detection

@SET WRAPPER_DIR=%MAVEN_PROJECTBASEDIR%.mvn\wrapper
@SET WRAPPER_PROPERTIES=%WRAPPER_DIR%\maven-wrapper.properties
@SET WRAPPER_JAR=%WRAPPER_DIR%\maven-wrapper.jar
@SET DOWNLOAD_URL=https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar

@FOR /F "usebackq tokens=1,2 delims==" %%A IN ("%WRAPPER_PROPERTIES%") DO (
    @IF "%%A"=="distributionUrl" SET DISTRIBUTION_URL=%%B
)

@IF EXIST "%WRAPPER_JAR%" GOTO execute
@IF NOT EXIST "%WRAPPER_DIR%" (
  md "%WRAPPER_DIR%"
)

@IF NOT EXIST "%JAVA_HOME%" (
  @FOR /F "usebackq tokens=1 delims==" %%a IN (`where java 2^>NUL`) DO (
    @SET JAVA_CMD=%%a
    GOTO find_java_done
  )
) ELSE (
  SET "JAVA_CMD=%JAVA_HOME%\bin\java.exe"
)
:find_java_done

@SET "MVNW_VERBOSE=false"
@SET "JAVA_HOME=%JAVA_HOME%"

:download_wrapper
@echo Downloading Maven Wrapper...
powershell -Command "& {[Net.ServicePointManager]::SecurityProtocol=[Net.SecurityProtocolType]::Tls12; (New-Object Net.WebClient).DownloadFile('%DOWNLOAD_URL%','%WRAPPER_JAR%')}"
@IF NOT EXIST "%WRAPPER_JAR%" (
  echo Failed to download Maven Wrapper JAR. Please install Maven manually.
  exit /b 1
)

:execute
@SET JAVA_CMD=java
@IF NOT "%JAVA_HOME%"=="" SET "JAVA_CMD=%JAVA_HOME%\bin\java.exe"

@"%JAVA_CMD%" -Dmaven.multiModuleProjectDirectory="%MAVEN_PROJECTBASEDIR%." -classpath "%WRAPPER_JAR%" org.apache.maven.wrapper.MavenWrapperMain %*
