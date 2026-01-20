package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

    @FindBy(xpath = "//span[text()='Admin']")
    private WebElement admin;

    @FindBy(className = "oxd-userdropdown-tab")
    private WebElement profile_Icon;

    @FindBy(xpath = "//a[text()='Logout']")
    private WebElement logout;

    
    public HomePage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    
    public WebElement admin() {
        return admin;
    }

    public WebElement profileIcon() {
        return profile_Icon;
    }

    public WebElement logout() {
        return logout;
    }
}
