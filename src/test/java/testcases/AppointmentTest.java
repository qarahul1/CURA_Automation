package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AppointmentPage;
import pages.LoginPage;

public class AppointmentTest
        extends BaseTest {

    @Test
    public void verifyAppointmentBooking() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                "John Doe",
                "ThisIsNotAPassword");

        AppointmentPage appointment =
                new AppointmentPage(driver);

        appointment.bookAppointment(
                "26/12/2027",
                "Automation Test");

//        Assert.assertTrue(
//                driver.getPageSource()
//                        .contains("Appointment Confirmation"));
        System.out.println("Current URL: " + driver.getCurrentUrl());
        System.out.println("Page Title: " + driver.getTitle());

        System.out.println("Confirmation text found: " +
                driver.getPageSource().contains("Appointment Confirmation"));

        Assert.assertTrue(
                driver.getPageSource().contains("Appointment Confirmation"),
                "Appointment Confirmation text was not found on the page"
        );
    }
}