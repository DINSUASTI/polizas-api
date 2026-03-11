@ECHO OFF
SETLOCAL
SET BASE_DIR=%~dp0
SET WRAPPER_JAR=%BASE_DIR%\.mvn\wrapper\maven-wrapper.jar
IF NOT EXIST "%WRAPPER_JAR%" (
  ECHO maven-wrapper.jar no encontrado. Descargando...
  javac "%BASE_DIR%\.mvn\wrapper\MavenWrapperDownloader.java"
  IF ERRORLEVEL 1 GOTO error
  java -cp "%BASE_DIR%\.mvn\wrapper" MavenWrapperDownloader
  IF ERRORLEVEL 1 GOTO error
)
java -Dmaven.multiModuleProjectDirectory="%BASE_DIR%" -cp "%WRAPPER_JAR%" org.apache.maven.wrapper.MavenWrapperMain %*
IF ERRORLEVEL 1 GOTO error
GOTO end
:error
ECHO Error ejecutando Maven Wrapper.
EXIT /B 1
:end
ENDLOCAL
