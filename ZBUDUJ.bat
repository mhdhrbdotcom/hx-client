@echo off
setlocal
cd /d "%~dp0"
set "TOOLS=%~dp0.tools"
if not exist "%TOOLS%" mkdir "%TOOLS%"

if not exist "%TOOLS%\jdk\bin\java.exe" (
  echo [1/3] Pobieram JDK 21 ^(Temurin^)...
  powershell -NoProfile -ExecutionPolicy Bypass -Command "$ProgressPreference='SilentlyContinue'; Invoke-WebRequest 'https://api.adoptium.net/v3/binary/latest/21/ga/windows/x64/jdk/hotspot/normal/eclipse' -OutFile '%TOOLS%\jdk.zip'; if (Test-Path '%TOOLS%\jdk_tmp') {Remove-Item '%TOOLS%\jdk_tmp' -Recurse -Force}; Expand-Archive '%TOOLS%\jdk.zip' '%TOOLS%\jdk_tmp' -Force; if (Test-Path '%TOOLS%\jdk') {Remove-Item '%TOOLS%\jdk' -Recurse -Force}; Get-ChildItem '%TOOLS%\jdk_tmp' | Select-Object -First 1 | Move-Item -Destination '%TOOLS%\jdk'; Remove-Item '%TOOLS%\jdk_tmp' -Recurse -Force; Remove-Item '%TOOLS%\jdk.zip'"
  if errorlevel 1 goto fail
)

if not exist "%TOOLS%\gradle\bin\gradle.bat" (
  echo [2/3] Pobieram Gradle 9.2.1...
  powershell -NoProfile -ExecutionPolicy Bypass -Command "$ProgressPreference='SilentlyContinue'; Invoke-WebRequest 'https://services.gradle.org/distributions/gradle-9.2.1-bin.zip' -OutFile '%TOOLS%\gradle.zip'; if (Test-Path '%TOOLS%\gradle_tmp') {Remove-Item '%TOOLS%\gradle_tmp' -Recurse -Force}; Expand-Archive '%TOOLS%\gradle.zip' '%TOOLS%\gradle_tmp' -Force; if (Test-Path '%TOOLS%\gradle') {Remove-Item '%TOOLS%\gradle' -Recurse -Force}; Get-ChildItem '%TOOLS%\gradle_tmp' | Select-Object -First 1 | Move-Item -Destination '%TOOLS%\gradle'; Remove-Item '%TOOLS%\gradle_tmp' -Recurse -Force; Remove-Item '%TOOLS%\gradle.zip'"
  if errorlevel 1 goto fail
)

set "JAVA_HOME=%TOOLS%\jdk"
set "PATH=%JAVA_HOME%\bin;%PATH%"

echo [3/3] Buduje moda ^(pierwszy raz trwa kilka minut^)...
call "%TOOLS%\gradle\bin\gradle.bat" build --no-daemon
if errorlevel 1 goto fail

if not exist "%APPDATA%\.minecraft\mods" mkdir "%APPDATA%\.minecraft\mods"
copy /Y "build\libs\hx-client-0.1.0.jar" "%APPDATA%\.minecraft\mods\" >nul
if errorlevel 1 goto fail

echo.
echo GOTOWE: hx-client-0.1.0.jar skopiowany do %APPDATA%\.minecraft\mods
echo W tym folderze musi byc tez Fabric API 0.141.5+1.21.11 i dzialac Fabric Loader 0.18.2+.
pause
exit /b 0

:fail
echo.
echo BLAD. Zrob zrzut tego okna i wklej mi tresc bledu.
pause
exit /b 1
