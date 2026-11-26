package reports;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {

            String timestamp =
                    new SimpleDateFormat(
                            "dd-MM-yyyy_HH-mm-ss")
                            .format(new Date());

            String reportPath =
                    System.getProperty("user.dir")
                            + "/reports/ExtentReport_"
                            + timestamp
                            + ".html";

            ExtentSparkReporter spark =
                    new ExtentSparkReporter(
                            reportPath);

            spark.config().setDocumentTitle(
                    "CURA Automation Report");

            spark.config().setReportName(
                    "Automation Test Execution");

            extent = new ExtentReports();

            extent.attachReporter(spark);

            extent.setSystemInfo(
                    "Tester",
                    "Rahul Kumar");

            extent.setSystemInfo(
                    "Framework",
                    "Selenium + Java + TestNG");

            extent.setSystemInfo(
                    "Environment",
                    "QA");
        }

        return extent;
    }
}