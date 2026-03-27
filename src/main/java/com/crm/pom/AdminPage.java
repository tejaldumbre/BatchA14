package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPage {

    @FindBy(xpath = "//span[text()='Admin']")
    public WebElement adminMenu;

    @FindBy(xpath = "//h6[text()='Admin']")
    public WebElement adminText;

    public AdminPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}