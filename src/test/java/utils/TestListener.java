package utils;

import base.BaseTest;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.*;
import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class TestListener implements ITestListener {

    // WHY: one folder per run, timestamp name so runs don't overwrite
    private static String runFolder;
    private final List<String> rows = new ArrayList<>();

    public void onStart(ITestContext context) {
        String ts = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
        runFolder = "src/test/resources/reports/Run_" + ts;
        try {
            Files.createDirectories(Paths.get(runFolder, "screenshots"));
        } catch (Exception e) {
            System.out.println("Report folder error: " + e.getMessage());
        }
        System.out.println("Report folder: " + runFolder);
    }

    public void onTestSuccess(ITestResult r) {
        String shot = "";
        if ("Y".equalsIgnoreCase(ConfigReader.get("screenshotOnPass"))) {
            shot = capture(r.getName());
        }
        rows.add(row(r.getName(), "PASS", shot));
        System.out.println("PASS: " + r.getName());
    }

    public void onTestFailure(ITestResult r) {
        String shot = "";
        if ("Y".equalsIgnoreCase(ConfigReader.get("screenshotOnFail"))) {
            shot = capture(r.getName());
        }
        rows.add(row(r.getName(), "FAIL", shot));
        System.out.println("FAIL: " + r.getName());
    }

    public void onTestSkipped(ITestResult r) {
        rows.add(row(r.getName(), "SKIP", ""));
        System.out.println("SKIP: " + r.getName());
    }

    // WHY: after suite finishes, write HTML report into run folder
    public void onFinish(ITestContext context) {
        String html = "<html><head><title>Practice Framework Report</title></head>"
                + "<body style='font-family:Arial;background:#f6f8fa;margin:0;padding:24px'>"
                + "<div style='max-width:760px;margin:auto'>"
                + "<h1>Practice Automation Framework</h1>"
                + "<p><b>Suite:</b> PracticeSuite<br><b>Run folder:</b> " + runFolder
                + "<br><b>Passed:</b> " + context.getPassedTests().size()
                + " &nbsp; <b>Failed:</b> " + context.getFailedTests().size()
                + " &nbsp; <b>Skipped:</b> " + context.getSkippedTests().size() + "</p>"
                + String.join("", rows)
                + "</div></body></html>";
        try {
            Files.writeString(Paths.get(runFolder, "index.html"), html);
            System.out.println("HTML report: " + runFolder + "/index.html");
        } catch (Exception e) {
            System.out.println("Report write error: " + e.getMessage());
        }
    }

    private String row(String name, String status, String shot) {
        String color = status.equals("PASS") ? "#1a7f37"
                : status.equals("FAIL") ? "#cf222e" : "#9a6700";
        String img = shot.isEmpty()
                ? "<p style='color:#666'>No screenshot (config N)</p>"
                : "<a href='" + shot + "' target='_blank'>"
                + "<img src='" + shot + "' style='width:520px;max-width:100%;"
                + "border:1px solid #ccc;border-radius:8px'/></a>"
                + "<p style='color:#666;font-size:12px'>Click image to enlarge</p>";
        return "<div style='background:#fff;border:1px solid #ddd;border-radius:10px;"
                + "padding:16px;margin:14px 0'>"
                + "<h3 style='margin:0 0 6px'>" + name + "</h3>"
                + "<span style='background:" + color + ";color:#fff;padding:3px 12px;"
                + "border-radius:12px;font-weight:bold'>" + status + "</span>"
                + "<div style='margin-top:12px'>" + img + "</div></div>";
    }

    // WHY: one place to capture screenshot, config decides Y/N
    private String capture(String testName) {
        try {
            File src = ((TakesScreenshot) BaseTest.driver)
                    .getScreenshotAs(OutputType.FILE);
            Path dest = Paths.get(runFolder, "screenshots", testName + ".png");
            Files.copy(src.toPath(), dest, StandardCopyOption.REPLACE_EXISTING);
            return "screenshots/" + testName + ".png";
        } catch (Exception e) {
            System.out.println("Screenshot error: " + e.getMessage());
            return "";
        }
    }

}

