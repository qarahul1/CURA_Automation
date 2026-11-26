package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class HistoryTest
        extends BaseTest {

    @Test
    public void verifyHistoryPage() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "John Doe",
                "ThisIsNotAPassword");

        driver.navigate()
                .to("https://katalon-demo-cura.herokuapp.com/history.php#history");

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("history"));
    }
}