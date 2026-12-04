package com.group07.gmail.listeners;

import com.group07.gmail.base.BaseGmailTest;
import org.testng.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Tu dong tao file HTML Test Report chi tiet cho ca 3 chuc nang (CN7, CN8, CN9)
 * tai thu muc Test Report - Group 07.
 */
public class HtmlReportListener implements ITestListener, ISuiteListener {

    private static class Record {
        String suiteTest;
        String method;
        String description;
        String status;
        long durationMs;
        String error;
        String screenshotPath;
    }

    private final List<Record> records = Collections.synchronizedList(new ArrayList<>());
    private long suiteStartTime;

    @Override
    public void onStart(ISuite suite) {
        suiteStartTime = System.currentTimeMillis();
        records.clear();
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String shot = BaseGmailTest.captureScreenshot("PASS_" + result.getMethod().getMethodName());
        addRecord(result, "PASS", null, shot);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String shot = BaseGmailTest.captureScreenshot("REPORT_" + result.getMethod().getMethodName());
        String msg = result.getThrowable() != null ? result.getThrowable().getMessage() : "Assertion/Execution Failed";
        addRecord(result, "FAIL", msg, shot);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String msg = result.getThrowable() != null ? result.getThrowable().getMessage() : "Skipped";
        addRecord(result, "SKIP", msg, null);
    }

    private void addRecord(ITestResult result, String status, String err, String shot) {
        Record r = new Record();
        r.suiteTest = result.getTestContext().getName();
        r.method = result.getMethod().getMethodName();
        r.description = result.getMethod().getDescription() != null ? result.getMethod().getDescription() : r.method;
        r.status = status;
        r.durationMs = result.getEndMillis() - result.getStartMillis();
        r.error = err;
        r.screenshotPath = shot;
        records.add(r);
    }

    @Override
    public void onFinish(ISuite suite) {
        long totalMs = System.currentTimeMillis() - suiteStartTime;
        long pass = records.stream().filter(r -> "PASS".equals(r.status)).count();
        long fail = records.stream().filter(r -> "FAIL".equals(r.status)).count();
        long skip = records.stream().filter(r -> "SKIP".equals(r.status)).count();
        int total = records.size();

        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html><html lang='vi'><head><meta charset='UTF-8'>")
                .append("<title>Test Report - Truong Trong Nhan (23130217) - Selenium</title>")
                .append("<style>")
                .append("body{font-family:'Segoe UI',Arial,sans-serif;background:#f4f6f9;margin:0;padding:24px;color:#202124;}")
                .append(".card{background:#fff;border-radius:10px;padding:20px;box-shadow:0 2px 8px rgba(0,0,0,.08);margin-bottom:20px;}")
                .append("h1{margin:0 0 6px;color:#1a73e8;font-size:22px;}")
                .append(".meta{color:#5f6368;font-size:13px;}")
                .append(".stats{display:flex;gap:14px;flex-wrap:wrap;margin-top:16px;}")
                .append(".stat{flex:1;min-width:140px;padding:14px;border-radius:8px;text-align:center;color:#fff;font-weight:600;}")
                .append(".total{background:#1a73e8;}.pass{background:#1e8e3e;}.fail{background:#d93025;}.skip{background:#f9ab00;color:#202124;}.time{background:#5f6368;}")
                .append(".stat span{display:block;font-size:26px;margin-top:4px;}")
                .append("table{width:100%;border-collapse:collapse;background:#fff;border-radius:10px;overflow:hidden;box-shadow:0 2px 8px rgba(0,0,0,.08);}")
                .append("th,td{padding:10px 12px;border-bottom:1px solid #e0e0e0;text-align:left;font-size:13px;vertical-align:top;}")
                .append("th{background:#f1f3f4;font-weight:700;}")
                .append(".badge{padding:3px 9px;border-radius:12px;font-weight:700;font-size:11px;display:inline-block;}")
                .append(".b-PASS{background:#e6f4ea;color:#137333;}.b-FAIL{background:#fce8e6;color:#c5221f;}.b-SKIP{background:#fef7e0;color:#b06000;}")
                .append("</style></head><body>");

        html.append("<div class='card'>")
                .append("<h1>TEST REPORT - GROUP 07 (JAVA SELENIUM + TESTNG)</h1>")
                .append("<div class='meta'>Sinh vien: <b>Truong Trong Nhan (23130217)</b> | SUT: <code>https://mail.google.com</code> | Ngay chay: ")
                .append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")))
                .append("</div>")
                .append("<div class='stats'>")
                .append("<div class='stat total'>Tong TC<span>").append(total).append("</span></div>")
                .append("<div class='stat pass'>Passed<span>").append(pass).append("</span></div>")
                .append("<div class='stat fail'>Failed<span>").append(fail).append("</span></div>")
                .append("<div class='stat skip'>Skipped<span>").append(skip).append("</span></div>")
                .append("<div class='stat time'>Thoi gian<span>").append(String.format("%.1fs", totalMs / 1000.0)).append("</span></div>")
                .append("</div></div>");

        html.append("<div class='card'><table><thead><tr>")
                .append("<th>#</th><th>Module</th><th>Test Method</th><th>Mo ta Test Case</th><th>Trang thai</th><th>Thoi gian</th><th>Chi tiet / Minh chung</th>")
                .append("</tr></thead><tbody>");

        int idx = 1;
        for (Record r : records) {
            html.append("<tr><td>").append(idx++).append("</td>")
                    .append("<td>").append(esc(r.suiteTest)).append("</td>")
                    .append("<td><code>").append(esc(r.method)).append("</code></td>")
                    .append("<td>").append(esc(r.description)).append("</td>")
                    .append("<td><span class='badge b-").append(r.status).append("'>").append(r.status).append("</span></td>")
                    .append("<td>").append(r.durationMs).append(" ms</td><td>");
            if (r.error != null) {
                html.append("<div>").append(esc(r.error)).append("</div>");
            }
            if (r.screenshotPath != null) {
                html.append("<div><a href='file:///").append(r.screenshotPath.replace("\\", "/")).append("'>Xem Screenshot</a></div>");
            }
            html.append("</td></tr>");
        }
        html.append("</tbody></table></div></body></html>");

        writeReport(Paths.get("target", "TestReport_TruongTrongNhan_Selenium.html"), html.toString());
        writeReport(Paths.get("..", "..", "Test Report - Group 07", "Test Report - TruongTrongNhan - Full - Selenium.html").normalize(), html.toString());
    }

    private void writeReport(Path path, String content) {
        try {
            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }
            Files.writeString(path, content, StandardCharsets.UTF_8);
        } catch (IOException ignored) {
        }
    }

    private String esc(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
