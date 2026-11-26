package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import base.DriverManager;
import reports.ExtentManager;
import utilities.ScreenshotUtils;

public class TestListener implements ITestListener {

    private static ExtentReports extent =
            ExtentManager.getInstance();

    private static ThreadLocal<ExtentTest> test =
            new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest extentTest =
                extent.createTest(
                        result.getMethod()
                                .getMethodName());

        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(
            ITestResult result) {

        test.get().pass(
                "Test Passed Successfully");
    }

    @Override
    public void onTestFailure(
            ITestResult result) {

        test.get().fail(
                result.getThrowable());

        try {

            String screenshotPath =
                    ScreenshotUtils.takeScreenshot(
                            DriverManager.getDriver(),
                            result.getMethod()
                                    .getMethodName());

            test.get()
                    .addScreenCaptureFromPath(
                            screenshotPath);

        } catch (Exception e) {

            test.get().fail(
                    "Screenshot capture failed");
        }
    }

    @Override
    public void onTestSkipped(
            ITestResult result) {

        test.get().skip(
                "Test Skipped");
    }

    @Override
    public void onFinish(
            ITestContext context) {

        extent.flush();
    }
}