package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.nio.file.Files;
import java.nio.file.Paths;

public class ExtentManager {
    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {
            try {
                String reportDir=System.getProperty("user.dir") + "/report/";
                Files.createDirectories(Paths.get(reportDir));

                String reportPath=reportDir + "ExtentReport.html";

                ExtentSparkReporter reporter=new ExtentSparkReporter(reportPath);
                reporter.config().setReportName("Automation Report");
                reporter.config().setDocumentTitle("Test Results");

                extent=new ExtentReports();
                extent.attachReporter(reporter);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return extent;
    }
}