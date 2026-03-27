package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PimPage {

    @FindBy(xpath = "//span[text()='PIM']")
    public WebElement pimMenu;

    @FindBy(xpath = "//h6[text()='PIM']")
    public WebElement pimText;

    public PimPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}