package com.crm.BaseClass;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.pom.Login;

public class OrangeLoginBaseClass {
	WebDriver driver = new ChromeDriver();
	@Test
	public void login() throws IOException {
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\Orangecredentials.properties");
		prop.load(fis);
		Login log = new Login(driver);
		log.username().sendKeys(prop.getProperty("Username"));
		log.password().sendKeys(prop.getProperty("Password"));
		log.loginButton().click();
	}
	}