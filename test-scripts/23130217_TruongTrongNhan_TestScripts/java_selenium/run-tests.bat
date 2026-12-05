@echo off
chcp 65001 >nul
cd /d "%~dp0"
echo === Chay Selenium + TestNG (80 Test Cases: CN7 + CN8 + CN9) ===
echo Luu y: Neu muon chay 1 chuc nang rieng, dung lenh:
echo   mvn test -Dtest=CN7_ReplyForwardTest
echo   mvn test -Dtest=CN8_SearchMailTest
echo   mvn test -Dtest=CN9_ManageLabelsTest
echo.
mvn test
echo.
echo Bao cao HTML duoc luu tai:
echo   ..\..\Test Report - Group 07\Test Report - TruongTrongNhan - Full - Selenium.html
pause
