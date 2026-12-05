# Hướng dẫn chạy `TaoFileLon.ps1` – Test Data Gmail CN5

> \*\*Dành cho:\*\* Nhóm 07 – phần kiểm thử CN4–CN6 (Katalon Studio, Windows 11).  
> \*\*Mục đích:\*\* Tạo hai tệp nhị phân giả lập `file\_17MiB.bin` và `file\_11MiB.bin` cho bài kiểm thử đính kèm tệp dung lượng lớn trong Gmail (`CN5\_TC09`, `CN5\_TC10`). Script \*\*không chứa dữ liệu cá nhân\*\*.

## 1\. Cần chuẩn bị gì?

* Máy tính Windows 10/11 có **Windows PowerShell** hoặc **PowerShell 7**.
* Bộ `GmailTesting.zip` và file `TaoFileLon.ps1` do nhóm cung cấp.
* Quyền ghi vào `C:\\GmailTesting`; nên có ít nhất **30 MiB dung lượng trống** (hai file chiếm tổng cộng 28 MiB, chưa kể các file test khác).
* Trong `Keywords/gmail/GmailConfig.groovy`, đường dẫn `DATA\_DIR` phải trỏ về `C:\\GmailTesting` nếu sử dụng cấu hình mặc định của project.

**Lưu ý:** `TaoFileLon.ps1` tạo file **ngay trong thư mục chứa script**, không nhất thiết là thư mục đang mở trên PowerShell. Vì vậy hãy bảo đảm script nằm trong `C:\\GmailTesting` trước khi chạy.

## 2\. Giải nén và đặt file đúng vị trí

1. Tìm file `GmailTesting.zip` trong `test-data/23130041\_NguyenKhoaDang/` hoặc tải từ Drive của nhóm.
2. Nhấp chuột phải vào ZIP → **Extract All / Giải nén tất cả**.
3. Chép thư mục `GmailTesting` sau giải nén vào ổ `C:`. Cấu trúc cần có:

```text
C:\\GmailTesting\\
├── TaoFileLon.ps1
├── test\_a.txt
├── test\_b.pdf
├── test\_c.docx
├── test\_photo.png
└── tệp\_thử\_nghiệm.txt
```

Nếu ZIP đã có sẵn hai file `.bin` thì có thể bỏ qua bước sinh file; chạy script lại sẽ **ghi đè** hai file đó.

**Tránh giải nén lồng thư mục** thành `C:\\GmailTesting\\GmailTesting\\TaoFileLon.ps1`. Nếu gặp trường hợp này, hãy chuyển các file ra `C:\\GmailTesting`.

## 3\. Cách mở PowerShell tại thư mục dữ liệu

**Cách A (dễ nhất):**

1. Nhấn `Win + E` mở **File Explorer**.
2. Truy cập `C:\\GmailTesting`.
3. Nhấp thanh địa chỉ của File Explorer, nhập `powershell` rồi nhấn **Enter**.
4. Cửa sổ PowerShell sẽ mở ngay tại thư mục chứa script.

**Cách B:**

1. Nhấn `Win`, tìm **PowerShell** hoặc **Windows Terminal**, rồi mở.
2. Gõ:

```powershell
cd 'C:\\GmailTesting'
Get-ChildItem -Name
```

3. Kiểm tra danh sách có `TaoFileLon.ps1`. Nếu không có, kiểm tra lại bước giải nén.

## 4\. Chạy file `TaoFileLon.ps1`

Chạy lệnh sau trong PowerShell:

```powershell
.\\TaoFileLon.ps1
```

Khi thành công, màn hình sẽ in thông báo tương tự:

```text
Created C:\\GmailTesting\\file\_17MiB.bin (17 MiB)
Created C:\\GmailTesting\\file\_11MiB.bin (11 MiB)
```

Script sử dụng `\[System.IO.File]::Open(..., FileMode.Create)` và `SetLength(...)` để tạo hai tệp đúng dung lượng. **FileMode.Create sẽ ghi đè tệp cùng tên nếu đã tồn tại**, nên không đặt dữ liệu thật dưới hai tên file này.

### Nếu PowerShell báo "running scripts is disabled on this system"

Đây là chính sách thực thi của PowerShell, không phải lỗi Katalon hay Gmail. Chỉ khi đã xác nhận file `.ps1` là script tin cậy trong project của nhóm, bạn có thể chạy một lần bằng lệnh sau:

```powershell
powershell.exe -NoProfile -ExecutionPolicy Bypass -File "C:\\GmailTesting\\TaoFileLon.ps1"
```

Lệnh này tạo **một tiến trình PowerShell riêng** với chính sách tạm thời; không yêu cầu thay đổi Execution Policy toàn máy. Nếu máy do trường/trường học hoặc tổ chức quản lý và vẫn chặn, hãy làm theo quy định quản trị thay vì cố vượt qua chính sách bảo mật.

## 5\. Xác minh các file đã được tạo

Trong PowerShell, chạy:

```powershell
Get-Item 'C:\\GmailTesting\\file\_17MiB.bin', 'C:\\GmailTesting\\file\_11MiB.bin' |
    Select-Object Name, Length, FullName
```

Kết quả kỳ vọng:

|Tên file|Kích thước|Số byte|
|-|-:|-:|
|`file\_17MiB.bin`|17 MiB|`17,825,792`|
|`file\_11MiB.bin`|11 MiB|`11,534,336`|
|**Tổng**|**28 MiB**|**29,360,128**|

Có thể kiểm tra tự động bằng:

```powershell
$folder = 'C:\\GmailTesting'
$ok17 = (Get-Item "$folder\\file\_17MiB.bin").Length -eq (17 \* 1MB)
$ok11 = (Get-Item "$folder\\file\_11MiB.bin").Length -eq (11 \* 1MB)
Write-Host "17 MiB dung: $ok17; 11 MiB dung: $ok11"
```

Kết quả mong đợi: `17 MiB dung: True; 11 MiB dung: True`.

> \*\*Giải thích:\*\* `MiB` là bội số của 1,048,576 byte. Windows PowerShell dùng `1MB` theo quy ước nhị phân 1,048,576 byte, trùng với cách script tính bằng `1024 \* 1024`.

## 6\. Dùng các file này để chạy test trong Katalon Studio

1. Mở project `Gmail45\_KatalonStudio\_JavaSelenium` trong **Katalon Studio 11.7.0**.
2. Vào `Keywords/gmail/GmailConfig.groovy`, bảo đảm `DATA\_DIR = 'C:\\\\GmailTesting'`.
3. Chuẩn bị Chrome đã đăng nhập bằng **tài khoản thử nghiệm do nhóm quản lý** theo README của project.
4. Chạy:

   * `CN5\_TC09`: thử đính kèm `file\_17MiB.bin`.
   * `CN5\_TC10`: thử đính kèm `file\_17MiB.bin` và `file\_11MiB.bin` (tổng 28 MiB).
5. Kiểm tra **kết quả thực tế** trên Gmail và lưu Screenshot/Log/Report vào Evidence; việc tên file xuất hiện chưa đủ chứng minh upload hoàn tất.

**Quan trọng:** Gmail có thể chặn tệp nhị phân theo chính sách an toàn hoặc dùng Google Drive khi tệp vượt giới hạn. Hãy ghi nhận hành vi thực tế và đối chiếu Expected Result; **không tự động coi một cảnh báo hoặc chuyển sang Drive là defect**.

## 7\. Xử lý lỗi thường gặp

|Biểu hiện|Nguyên nhân có thể|Hướng xử lý|
|-|-|-|
|`The term '.\\\\TaoFileLon.ps1' is not recognized`|Đang ở sai thư mục hoặc thiếu file|`cd 'C:\\GmailTesting'`; chạy `Get-ChildItem` để kiểm tra|
|`running scripts is disabled`|PowerShell Execution Policy|Chạy bằng lệnh `powershell.exe -NoProfile -ExecutionPolicy Bypass -File ...` ở mục 4 nếu được phép|
|`Access to the path is denied`|Không có quyền ghi hoặc file đang bị sử dụng|Đóng ứng dụng đang sử dụng file; kiểm tra quyền thư mục hoặc chọn thư mục test được cấp quyền rồi sửa `DATA\_DIR` tương ứng|
|File được tạo ở thư mục khác|Script nằm ở nơi khác|Chuyển `TaoFileLon.ps1` vào `C:\\GmailTesting` rồi chạy lại|
|Katalon báo `BLOCKED - khong tim thay tep`|`DATA\_DIR` không trùng vị trí file|Kiểm tra `GmailConfig.groovy` và `Test-Path 'C:\\GmailTesting\\file\_17MiB.bin'`|
|TC09/TC10 có cảnh báo upload|Chính sách xử lý file của Gmail|Chụp Evidence, kiểm tra luồng xử lý; không sửa Expected Result để ép Passed|



