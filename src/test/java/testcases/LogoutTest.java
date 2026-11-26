package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import com.cura.pages.SidebarPage;

public class LogoutTest
        extends BaseTest {

    @Test
    public void verifyLogout() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                "John Doe",
                "ThisIsNotAPassword");

        com.cura.pages.SidebarPage sidebar =
                new SidebarPage(driver);

        sidebar.logout();

        //System.out.println(driver.getCurrentUrl());
        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("https://katalon-demo-cura.herokuapp.com/"));
    }
}
