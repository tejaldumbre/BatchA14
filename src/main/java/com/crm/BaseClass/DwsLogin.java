//package com.crm.BaseClass;

//import org.openqa.selenium.By;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.testng.annotations.AfterClass;
//import org.testng.annotations.AfterMethod;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.BeforeMethod;
//
//public class DwsLogin {
//    
//    	 public static ChromeDriver driver = null;
//         @BeforeClass
//    	 public static void preCondition() throws InterruptedException {
//        
//        			String browser ="chrome";
//        			if(browser.equals("chrome")) {
//        				driver = new ChromeDriver();
//        				
//        			}
//        			else if(browser.equals("edge")) {
//        				driver = new EdgeDriver();
//        			}
//        			else if(browser.equals("firefox")) {
//        				driver = new FirefoxDriver();
//        				
//        			}
//        			driver.manage().window().maximize();
//        			Thread.sleep(1000);
//        			driver.get("https://demowebshop.tricentis.com/");
//        			
//        			
//    			driver = new ChromeDriver();
//    			driver.manage().window().maximize();
//    			Thread.sleep(1000);
//    			driver.get("https://demowebshop.tricentis.com/");
//    		}
//           @BeforeMethod
//    	  public static void Login() {
//    			driver.findElement(By.className("ico-login")).click();
//    			driver.findElement(By.id("Email")).sendKeys("admin02@gmail.com");
//    			driver.findElement(By.name("Password")).sendKeys("Admin");
//    			driver.findElement(By.cssSelector(".button-1.login-button")).click();
//    		}
//           @AfterMethod
//    		public static void Logout() {
//    			driver.findElement(By.linkText("Log out")).click();
//    		}
//            @AfterClass
//    		public static void postCondition() {
//    			driver.close();
//    		}
//	}



package com.crm.BaseClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class DwsLogin {

    public WebDriver driver = null;

    @BeforeClass
    public void preCondition() {

        String browser = "chrome";

        if(browser.equals("chrome")) {
            driver = new ChromeDriver();
        }
        else if(browser.equals("edge")) {
            driver = new EdgeDriver();
        }
        else if(browser.equals("firefox")) {
            driver = new FirefoxDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demowebshop.tricentis.com/");
    }

    @BeforeMethod
    public void login() {
        driver.findElement(By.className("ico-login")).click();
        driver.findElement(By.id("Email")).sendKeys("admin02@gmail.com");
        driver.findElement(By.name("Password")).sendKeys("Admin");
        driver.findElement(By.cssSelector(".button-1.login-button")).click();
    }

    @AfterMethod
    public void logout() {
        driver.findElement(By.linkText("Log out")).click();
    }

    @AfterClass
    public void postCondition() {
        driver.quit();
    }
}