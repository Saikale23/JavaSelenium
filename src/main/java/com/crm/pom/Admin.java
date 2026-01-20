package com.crm.pom;



import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;

import org.openqa.selenium.support.PageFactory;



public class Admin {



    @FindBy(xpath = "//button[contains(@class,'oxd-button')]")

    private WebElement add_plus;



    @FindBy(xpath = "//div[@class='oxd-select-wrapper']")

    private WebElement user_role;



    @FindBy(xpath = "(//div[@class='oxd-select-wrapper'])[2]")

    private WebElement status;



    @FindBy(xpath = "//div[@class='oxd-autocomplete-wrapper']")

    private WebElement employee_name;



    @FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")

    private WebElement username;



    @FindBy(xpath = "(//input[@type='password'])[1]")

    private WebElement password;



    @FindBy(xpath = "(//input[@type='password'])[2]")

    private WebElement confirm_password;



    @FindBy(xpath = "//button[@type='submit' and text()=' Save ']")

    private WebElement save;



    public Admin(WebDriver driver) {

        PageFactory.initElements(driver, this);

    }



    public WebElement addPlus() {

        return add_plus;

    }



    public WebElement userRole() {

        return user_role;

    }



    public WebElement status() {

        return status;

    }



    public WebElement employeeName() {

        return employee_name;

    }



    public WebElement username() {

        return username;

    }



    public WebElement password() {

        return password;

    }



    public WebElement confirmPassword() {

        return confirm_password;

    }



    public WebElement save() {

        return save;

    }

}
