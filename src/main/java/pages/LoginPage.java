package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BasePage;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {

        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(id="btn-make-appointment")
    private WebElement makeAppointmentBtn;

    @FindBy(id="txt-username")
    private WebElement usernameTextbox;

    @FindBy(id="txt-password")
    private WebElement passwordTextbox;

    @FindBy(id="btn-login")
    private WebElement loginBtn;

    public void clickMakeAppointment() {
        click(makeAppointmentBtn);
    }

    public void enterUsername(String username) {
        enterText(usernameTextbox,username);
    }

    public void enterPassword(String password) {
        enterText(passwordTextbox,password);
    }

    public void clickLogin() {
        click(loginBtn);
    }

    public void login(String username,
                      String password) {

        clickMakeAppointment();
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
}