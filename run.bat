@echo off
setlocal
set "ROOT=%~dp0"
set "RUNTIME=D:\Download\RiseData\.runtime\7d2a534a2415d477fadd\runtime"
set "JAVAW=%RUNTIME%\java\bin\javaw.exe"
set "NATIVES=%RUNTIME%\natives"
set "ASSETS=D:\Download\RiseData\game\assets"
set "GAMEDIR=D:\Download\RiseTestGame"
set "LOGDIR=%GAMEDIR%\logs"

if not exist "%ROOT%dist\Rise-1.8.9-built.jar" (
    echo [run.bat] Missing dist\Rise-1.8.9-built.jar - run RiseCleanBuild.java build first.
    pause
    exit /b 1
)
if not exist "%GAMEDIR%" mkdir "%GAMEDIR%"
if not exist "%LOGDIR%" mkdir "%LOGDIR%"

set "PATH=%NATIVES%;%RUNTIME%\java\bin;%PATH%"
cd /d "%GAMEDIR%"

start "" "%JAVAW%" ^
  -Xms2048M ^
  -Xmx4096M ^
  -XX:+UseG1GC ^
  -XX:+UnlockExperimentalVMOptions ^
  -XX:G1NewSizePercent=20 ^
  -XX:G1ReservePercent=20 ^
  -XX:MaxGCPauseMillis=50 ^
  -XX:G1HeapRegionSize=32M ^
  -XX:+DisableExplicitGC ^
  -XX:+ParallelRefProcEnabled ^
  --enable-native-access=ALL-UNNAMED ^
  -Dfile.encoding=UTF-8 ^
  -Dstdout.encoding=UTF-8 ^
  -Dstderr.encoding=UTF-8 ^
  --add-opens java.base/java.nio=ALL-UNNAMED ^
  --add-opens java.base/sun.nio.ch=ALL-UNNAMED ^
  -Dio.netty.tryReflectionSetAccessible=true ^
  -Drise.offline.username=DevPlayer ^
  -Drise.rawMouse=true ^
  -Djava.library.path="%NATIVES%" ^
  -cp "%ROOT%dist\Rise-1.8.9-built.jar;%ROOT%libs\Rise-1.8.9.jar;%ROOT%libs\libraries-1.0.jar" ^
  RiseBootstrap ^
  --username DevPlayer ^
  --uuid 00000000-0000-0000-0000-000000000001 ^
  --gameDir "%GAMEDIR%" ^
  --assetsDir "%ASSETS%" ^
  --assetIndex 1.8 ^
  --width 1100 ^
  --height 700
