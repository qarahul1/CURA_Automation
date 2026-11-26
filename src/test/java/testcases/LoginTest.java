package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import retry.RetryAnalyzer;

public class LoginTest extends BaseTest {

    @Test(retryAnalyzer =
            RetryAnalyzer.class)
    public void verifyValidLogin() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "John Doe",
                "ThisIsNotAPassword");

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("#appointment"));
    }
}