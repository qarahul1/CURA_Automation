package utilities;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {

    public static String takeScreenshot(
            WebDriver driver,
            String testName) {

        String destination =
                "screenshots/"
                        + testName
                        + "_"
                        + System.currentTimeMillis()
                        + ".png";

        File source =
                ((TakesScreenshot) driver)
                        .getScreenshotAs(
                                OutputType.FILE);

        try {

            FileUtils.copyFile(
                    source,
                    new File(destination));

        } catch (IOException e) {

            e.printStackTrace();
        }

        return destination;
    }
}