package Assertion;

import static org.testng.Assert.assertTrue;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class RealTimeAssertionAssignment1 {
@Test
public void main() throws InterruptedException	
{    
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	driver.findElement(By.className("ico-login")).click();
	driver.findElement(By.id("Email")).sendKeys("aarticsathe@gmail.com");
	driver.findElement(By.name("Password")).sendKeys("Aaru04");
	driver.findElement(By.cssSelector(".button-1.login-button")).click();
	Thread.sleep(1000);
	WebElement excellent=driver.findElement(By.id("pollanswers-1"));
	excellent.click();
	
	
	assertTrue(excellent.isSelected()," is not selected");
	System.out.println("excellent is selected");
	Thread.sleep(1000);
	WebElement good=driver.findElement(By.id("pollanswers-2"));
	good.click();
	
	
	assertTrue(good.isSelected()," is not selected");
	System.out.println("good is selected");
	Thread.sleep(1000);
	WebElement poor=driver.findElement(By.id("pollanswers-3"));
	poor.click();
	
	
	assertTrue(poor.isSelected()," is not selected");
	System.out.println("poor is selected");
	Thread.sleep(1000);
	WebElement vb=driver.findElement(By.id("pollanswers-4"));
	vb.click();
	
	
	assertTrue(vb.isSelected()," is not selected");
	System.out.println("very bad is selected");
	Thread.sleep(1000);
	driver.findElement(By.linkText("Log out")).click();
	driver.close();
}
}