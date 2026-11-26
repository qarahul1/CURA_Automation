package testcases;

import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AppointmentPage;
import pages.LoginPage;
import com.cura.pages.SidebarPage;
import utilities.WaitUtils;

public class EndToEndTest extends BaseTest {

    @Test
    public void verifyCompleteFlow() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "John Doe",
                "ThisIsNotAPassword");

        AppointmentPage appointment =
                new AppointmentPage(driver);

        appointment.bookAppointment(
                "26/11/2026",
                "End To End Booking");

//        Alert alert= driver.switchTo().alert();
//        //alert.accept();
//        alert.dismiss();

        WaitUtils waitUtils =
                new WaitUtils(driver);

        waitUtils.waitForUrlContains("#summary");


        System.out.println(
                driver.getCurrentUrl());

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("#summary"));

        SidebarPage sidebar =
                new SidebarPage(driver);

        sidebar.logout();
    }
}