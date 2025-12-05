@echo off
REM Build script for IT Ticketing System (Windows)
REM Compiles all Java files with MySQL connector

echo Compiling IT Ticketing System...
javac -cp ".;mysql-connector-java-8.0.19\mysql-connector-java-8.0.19.jar" *.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ====================================
    echo Compilation successful!
    echo ====================================
    echo.
    echo To run the application:
    echo   run.bat
    echo.
) else (
    echo.
    echo ====================================
    echo Compilation failed! Check errors above.
    echo ====================================
    echo.
)

pause
