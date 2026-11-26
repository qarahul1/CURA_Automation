package com.cura.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.*;

import base.BasePage;

public class SidebarPage extends BasePage{

    public SidebarPage(WebDriver driver) {

        super(driver);
        PageFactory.initElements(driver,this);
    }

    @FindBy(id="menu-toggle")
    private WebElement menuToggle;

    @FindBy(linkText="Logout")
    private WebElement logoutLink;

    public void logout() {

        click(menuToggle);

        click(logoutLink);
    }
}
