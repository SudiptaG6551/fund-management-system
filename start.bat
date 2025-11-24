@echo off
cls

echo =========================================
echo == Setting up and Compiling Project ==
echo =========================================
echo.

set CLASSPATH=lib\*
set OUT_DIR=out

rem Clean up old output directory
if exist %OUT_DIR% (
    rd /s /q %OUT_DIR%
)
mkdir %OUT_DIR%

rem --- Copy resource files to the output directory ---
echo.
echo Copying resource files...
copy "src\config.properties" "%OUT_DIR%" > nul
copy "src\log4j2.xml" "%OUT_DIR%" > nul

rem --- Corrected compilation command ---
echo.
echo Compiling source files...
setlocal EnableDelayedExpansion
set JAVA_FILES=
for /r "src" %%a in (*.java) do set "JAVA_FILES=!JAVA_FILES! "%%a""
javac -cp "%CLASSPATH%" -d %OUT_DIR% %JAVA_FILES%

if %errorlevel% neq 0 (
    echo.
    echo == Compilation FAILED! ==
    echo.
    pause
    exit
)

echo.
echo == Compilation SUCCESSFUL! ==
echo.
echo =========================================
echo == Running Application... ==============
echo =========================================
echo.

rem Run the application with the corrected classpath
java -cp "%OUT_DIR%;%CLASSPATH%" ui.ClubFundApp

echo.
echo == Application Finished. ==
echo.
pause