package utilities;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;

public class WaitUtils {

    private WebDriverWait wait;

    public WaitUtils(WebDriver driver) {

        wait = new WebDriverWait(driver,
                Duration.ofSeconds(15));
    }

    public WebElement waitForVisibility(
            WebElement element) {

        return wait.until(
                ExpectedConditions.visibilityOf(element));
    }

    public void waitForClickable(
            WebElement element) {

        wait.until(
                ExpectedConditions.elementToBeClickable(element));
    }

    public boolean waitForUrlContains(
            String urlPart) {

        return wait.until(
                ExpectedConditions.urlContains(urlPart));
    }
}