@echo off
chcp 65001 >nul
set "CHROME_EXE=C:\Program Files\Google\Chrome\Application\chrome.exe"
if not exist "%CHROME_EXE%" set "CHROME_EXE=C:\Program Files (x86)\Google\Chrome\Application\chrome.exe"

echo Dang mo Chrome danh rieng cho Katalon Studio (port 9222)...
echo Hay dang nhap Gmail 1 lan trong cua so Chrome vua mo, sau do bam Run trong Katalon Studio!
start "" "%CHROME_EXE%" --remote-debugging-port=9222 --user-data-dir="%~dp0.chrome_profile" --no-first-run "https://mail.google.com"
