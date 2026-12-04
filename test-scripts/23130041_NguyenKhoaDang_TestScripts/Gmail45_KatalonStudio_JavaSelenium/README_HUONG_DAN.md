# HUONG DAN CHAY GMAIL 45 TEST CASE – KATALON STUDIO 11.7.0

## FILE QUAN TRONG
- `Gmail45_KatalonStudio_JavaSelenium.prj`: mo project bang Katalon Studio (File > Open Project).
- `Keywords/gmail/GmailConfig.groovy`: SUA DU LIEU THU O DAY TRUOC KHI CHAY.
- `Keywords/gmail/GmailUi.groovy`: Selenium Java API, locator cho Gmail, browser, assert.
- `Keywords/gmail/GmailCases.groovy`: code cua 45 kich ban (switch case theo ID).
- `Test Cases/00_SETUP_GMAIL.tc` va Scripts/00_SETUP_GMAIL: test ket noi Chrome.
- `Test Cases/CN4...`, `CN5...`, `CN6...`: 45 test case voi script rieng.
- `Test Suites/TS_CN4.ts`, TS_CN5.ts, TS_CN6.ts: chay rieng tung chuc nang.
- `Test Suites/TS_GMAIL_45.ts`: chay ca 45 case trong mot suite.
- `Test Suites/TSC_Gmail_All.ts`: collection 3 suites, chay SEQUENTIAL.

## BUOC 1 – CHROME KIEM THU RIENG
1. Windows PowerShell: (khong can Admin)
   & "$env:ProgramFiles\Google\Chrome\Application\chrome.exe" --remote-debugging-port=9222 --remote-debugging-address=127.0.0.1 --user-data-dir="C:\KatalonGmailProfile" "https://mail.google.com/mail/u/0/#inbox"
2. Dang nhap Gmail THU trong Chrome moi nay, KHONG DUNG PROFILE CHINH.
3. Kiem tra http://127.0.0.1:9222/json/version tren may local.
4. Trong Katalon Studio > Project > Settings > Desired Capabilities > WebUI > Chrome:
   Dat `goog:chromeOptions` (Dictionary) chua `debuggerAddress` = `127.0.0.1:9222`.
   CHU Y: ChromeDriver yeu cau debuggerAddress NAM TRONG goog:chromeOptions.
   Neu Katalon cua ban chon Name=debuggerAddress truc tiep ma mo Chrome moi,
   hay xoa key do va dung Dictionary goog:chromeOptions. Hoac cau hinh qua UI Chrome Options.
5. Neu Katalon mo Chrome moi thay vi profile da login: CHUA DUOC ket noi dung.

## BUOC 2 – MO PROJECT
1. Giai nen zip. Mo Katalon Studio > File > Open Project > chon file .prj.
2. Neu ban muon ghep vao project hien tai, dong Katalon Studio, sao luu project cu,
   sau do copy cac thu muc `Test Cases`, `Scripts`, `Keywords`, `Test Suites`
   sang thu muc project. Khong thay the file .prj hien co.
3. Mo `Keywords/gmail/GmailConfig.groovy`, sua:
   - EMAIL_A, EMAIL_B, EMAIL_C: cac dia chi THU ma ban/nhom SO HUU.
   - DATA_DIR: thu muc chua test_a.txt, test_b.pdf, test_c.docx, test_photo.png,
     tep thu Unicode, file_17MiB.bin va file_11MiB.bin (can tao bang TaoFileLon.ps1).
   - ALLOW_SEND=true chi khi da xac nhan dia chi nhan.
   - ALLOW_DISCARD_TEST_DRAFTS=true chi khi dong y huy CAC NHAP DO TEST TAO.
   - REQUIRE_FULL_VERIFICATION=true (mac dinh): cac case can nhin hop thu nhan
     se khong bao Passed gia; se bao chua hoan tat sau khi chay buoc tu dong.

## BUOC 3 – CHAY 1 TEST CASE TRUOC
1. Trong Test Explorer: Test Cases > CN4_Compose_Send > CN4_TC01.
2. Right click > Run with Chrome (hoac mo case va Play > Chrome).
3. Thu CN4_TC02 tiep: mo khung soan, nhap Subject/Body qua Selenium.sendKeys,
   thu nho, phuc hoi, assert ca hai. KHONG goi editContent hay innerHTML.
4. Case de lai thu nhap thu nghiem; TU DON dep sau khi kiem tra.

## BUOC 4 – CHAY SUITE
1. Chay TS_CN4 (16 case), sau do TS_CN5 (16), TS_CN6 (13).
2. Chay TS_GMAIL_45 neu muon ca 45 trong CUNG mot suite/session. Setup dau tien.
3. Hoac chay TSC_Gmail_All (3 suite lien tiep). Moi suite co setup de ket noi lai
   neu WebDriver cua suite truoc da bi Katalon dong. KHONG chay song song (Parallel).
4. Tuy trang thai va su thay doi Gmail, Selenium selectors co the can cap nhat.
   Neu sai locator thi KHONG CO NGHIA GMAIL CO DEFECT.

## GIOI HAN CHUA XAC MINH (DOC KY)
- Da xac minh file .side goc, tao day du 45 .tc + .groovy va XML suites.
- CHUA CHAY THUC TE tren Gmail/Katalon Studio tren may cua ban.
- Kiem tra Bcc privacy, nhan file sau khi gui, double-click co gui trung hay khong
  can xem tai hop thu nhan B/C. Cac case nay bao CAN DOI CHIEU THU CONG,
  va strict mode KHONG TINH PASSED chi dua tren nguoi gui.
- CN4_TC13/TC14: Gmail co the cho gui khong co Subject/Body; KHONG mac dinh
  phai co popup va khong coi hanh vi cho gui la defect.
- CN5_TC09/TC10: khi vuot gioi han co the chuyen Drive; do la hanh vi hop le.
- Katalon / Google co the thay doi DOM; moi locator nen verify lai.
- Code chi danh cho tai khoan thu, ko thu nghiem tren nguoi nhan la nguoi la.

## SUA LOI NHANH
- `Connection refused` -> Chrome chua mo cong 9222.
- Browser chua login -> dang nhap Chrome co profile C:\KatalonGmailProfile.
- `Cannot find element` -> mo F12, inspect DOM, sua locator tai GmailUi.groovy.
- `BLOCKED ALLOW_SEND=false` -> can sua config va xac nhan email test.
- `NEEDS MANUAL CHECK` -> chay thao tac doi chieu tai hop thu nguoi nhan, ghi Excel.
- `TrustedHTML` -> khong xuat hien vi helper CHI dung Selenium.sendKeys, khong gan innerHTML.

Nguon tham khao: https://docs.katalon.com/katalon-studio/create-test-cases/generate-test-steps-in-katalon-studio-script-view
Chrome: https://developer.chrome.com/blog/remote-debugging-port
