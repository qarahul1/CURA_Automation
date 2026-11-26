package base;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverManager {

    private static ThreadLocal<WebDriver> driver =
            new ThreadLocal<>();

    public static void initializeDriver() {

        WebDriverManager.chromedriver().setup();

        ChromeOptions options =
                new ChromeOptions();

        Map<String, Object> prefs =
                new HashMap<>();

        // Disable Chrome Password Manager
        prefs.put(
                "credentials_enable_service",
                false);

        prefs.put(
                "profile.password_manager_enabled",
                false);

        options.setExperimentalOption(
                "prefs",
                prefs);

        options.addArguments(
                "--disable-notifications");

        options.addArguments(
                "--disable-features=PasswordCheck");

        options.addArguments(
                "--start-maximized");

        driver.set(
                new ChromeDriver(options));
    }

    public static WebDriver getDriver() {

        return driver.get();
    }

    public static void quitDriver() {

        if(driver.get()!=null){

            driver.get().quit();

            driver.remove();
        }
    }
}