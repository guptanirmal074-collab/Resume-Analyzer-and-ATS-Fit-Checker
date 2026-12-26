@echo off
cd /d "%~dp0backend"
where mvn >nul 2>nul
if errorlevel 1 (
 echo ERROR: Maven is not installed or not in PATH.
 echo Install Maven and JDK 17 or newer, restart terminal and run this file again.
 pause
 exit /b 1
)
echo Starting Resume Analyzer at http://localhost:8081
mvn spring-boot:run
pause
