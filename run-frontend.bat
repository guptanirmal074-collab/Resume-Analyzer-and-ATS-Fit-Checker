@echo off
cd /d "%~dp0frontend"
where npm >nul 2>nul
if errorlevel 1 (
 echo ERROR: Install Node.js LTS first.
 pause
 exit /b 1
)
if not exist node_modules call npm install
call npm run dev
pause
