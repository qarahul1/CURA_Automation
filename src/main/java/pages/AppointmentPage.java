package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.*;

import base.BasePage;

public class AppointmentPage extends BasePage {

    public AppointmentPage(WebDriver driver) {

        super(driver);
        PageFactory.initElements(driver,this);
    }

    @FindBy(id="combo_facility")
    private WebElement facilityDropdown;

    @FindBy(id="chk_hospotal_readmission")
    private WebElement hospitalCheckbox;

    @FindBy(id="radio_program_medicaid")
    private WebElement medicaidRadio;

    @FindBy(id="txt_visit_date")
    private WebElement visitDate;

    @FindBy(id="txt_comment")
    private WebElement comments;

    @FindBy(id="btn-book-appointment")
    private WebElement bookAppointmentBtn;

    public void bookAppointment(String date,
                                String comment) {

        facilityDropdown.sendKeys(
                "Tokyo CURA Healthcare Center");

        click(hospitalCheckbox);

        click(medicaidRadio);

        enterText(visitDate,date);

        enterText(comments,comment);

        click(bookAppointmentBtn);
    }
}