package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utilities.WaitUtils;

public class BasePage {

    protected WebDriver driver;
    protected WaitUtils waitUtils;

    public BasePage(WebDriver driver) {

        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    protected void click(WebElement element) {
        waitUtils.waitForClickable(element);
        element.click();
    }

    protected void enterText(WebElement element,
                             String value) {

        WebElement ele =
                waitUtils.waitForVisibility(element);

        ele.clear();
        ele.sendKeys(value);
    }

    protected String getText(WebElement element) {

        return waitUtils
                .waitForVisibility(element)
                .getText();
    }

    protected boolean isDisplayed(
            WebElement element) {

        return waitUtils
                .waitForVisibility(element)
                .isDisplayed();
    }
}
