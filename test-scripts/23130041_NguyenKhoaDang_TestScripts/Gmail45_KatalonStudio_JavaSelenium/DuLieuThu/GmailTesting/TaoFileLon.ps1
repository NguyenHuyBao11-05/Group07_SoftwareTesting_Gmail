# Tao hai tep nhị phân phục vụ boundary test CN5. KHONG CHUA DU LIEU CA NHAN.
$dir = Split-Path -Parent $MyInvocation.MyCommand.Path
foreach ($f in @(@("file_17MiB.bin", 17), @("file_11MiB.bin", 11))) {
    $path = Join-Path $dir $f[0]
    $stream = [System.IO.File]::Open($path, [System.IO.FileMode]::Create)
    try { $stream.SetLength([int64]$f[1] * 1024 * 1024) } finally { $stream.Close() }
    Write-Host "Created $path ($($f[1]) MiB)"
}
