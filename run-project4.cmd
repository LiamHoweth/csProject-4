@echo off
setlocal
pushd "%~dp0" || exit /b 1

where javac >nul 2>&1
if errorlevel 1 goto missingJava
where java >nul 2>&1
if errorlevel 1 goto missingJava

if not exist bin mkdir bin
javac --release 17 -cp lib\JMapViewer.jar -d bin src\*.java
if errorlevel 1 goto failed

java -cp "bin;lib\JMapViewer.jar" Driver
if errorlevel 1 goto failed

popd
exit /b 0

:missingJava
echo A Java JDK 17 or newer must be available on PATH.
:failed
popd
pause
exit /b 1
