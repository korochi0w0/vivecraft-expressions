@echo off
setlocal
cd /d "%~dp0"
echo Building Vivecraft x Just Expressions... this window closes when done.
call :main > build-log.txt 2>&1
exit /b

:main
if not exist ".jdk\bin\java.exe" (
  echo === downloading portable Java 21 for this build only ===
  curl.exe -L -s -S -o jdk21.zip "https://api.adoptium.net/v3/binary/latest/21/ga/windows/x64/jdk/hotspot/normal/eclipse"
  mkdir .jdk-tmp
  tar -xf jdk21.zip -C .jdk-tmp
  for /d %%D in (.jdk-tmp\*) do move "%%D" .jdk
  rmdir .jdk-tmp
  del jdk21.zip
)
if not exist ".gradle-dist\gradle-8.8\bin\gradle.bat" (
  echo === downloading Gradle 8.8 ===
  curl.exe -L -s -S -o gradle.zip "https://services.gradle.org/distributions/gradle-8.8-bin.zip"
  mkdir .gradle-dist
  tar -xf gradle.zip -C .gradle-dist
  del gradle.zip
)
set "JAVA_HOME=%~dp0.jdk"
set "PATH=%JAVA_HOME%\bin;%PATH%"
echo === java -version ===
java -version
call .gradle-dist\gradle-8.8\bin\gradle.bat build --no-daemon
echo === EXIT %ERRORLEVEL% ===
exit /b
