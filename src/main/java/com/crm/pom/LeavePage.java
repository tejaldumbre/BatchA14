package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LeavePage {

    @FindBy(xpath = "//span[text()='Leave']")
    public WebElement leaveMenu;

    @FindBy(xpath = "//h6[text()='Leave']")
    public WebElement leaveText;

    public LeavePage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}