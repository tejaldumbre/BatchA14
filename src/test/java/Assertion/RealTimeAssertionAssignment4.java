package Assertion;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class RealTimeAssertionAssignment4 {
	@Test
	public void main() throws InterruptedException
	{    
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
	    driver.get("https://demowebshop.tricentis.com/");
	    String parent=driver.getWindowHandle();
	    driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("aarticsathe@gmail.com");
		driver.findElement(By.name("Password")).sendKeys("Aaru04");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		Thread.sleep(1000);
		String expected_url1="https://www.facebook.com/nopCommerce";
		driver.findElement(By.xpath("//a[contains(text(),'Facebook')]")).click();
		String actual_url1="https://www.facebook.com/nopCommerce";
		
		
		assertEquals(actual_url1,expected_url1);
		Thread.sleep(2000);
		System.out.println(" facebook open in another tab");
		String expected_url2="https://x.com/nopCommerce";
		driver.findElement(By.xpath("//a[contains(text(),'Twitter')]")).click();
		String actual_url2="https://x.com/nopCommerce";
		
		
		assertEquals(actual_url2,expected_url2);
		System.out.println(" twitter open in another tab");
		String expected_url3="https://www.youtube.com/user/nopCommerce";
		driver.findElement(By.xpath("//a[contains(text(),'YouTube')]")).click();
		String actual_url3="https://www.youtube.com/user/nopCommerce";
		
		
		assertEquals(actual_url3,expected_url3);
		System.out.println(" youtube open in another tab");
		String expected_url4="https://workspaceupdates.googleblog.com/";
		driver.findElement(By.xpath("//a[contains(text(),'Google+')]")).click();
		String actual_url4="https://workspaceupdates.googleblog.com/";
		
		
		assertEquals(actual_url4,expected_url4);
		System.out.println(" Google open in another tab");
		Thread.sleep(2000);
		driver.switchTo().window(parent);
		Thread.sleep(1000);
		driver.findElement(By.linkText("Log out")).click();
		driver.close();

	}
}