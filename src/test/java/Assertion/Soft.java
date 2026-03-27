package Assertion;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Soft {
	
	public static WebDriver driver = null;
	@Test
	
	public void main() throws InterruptedException {
	
	SoftAssert soft = new SoftAssert();
	
	// METHOD 1
	soft.assertNull(driver,"it doesnt contain null");
	System.out.println("it contains null");
	String expected_url = "https://demowebshop.tricentis.com";
	
	driver = new ChromeDriver();
	
	//METHOD 2
	soft.assertNotNull(driver, "contains null");
	System.out.println();
	
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(1000);
	
	String actual_url = driver.getCurrentUrl();
	
	
	//METHOD 3
	soft.assertEquals(actual_url,expected_url);
	
	//METHOD 4
	soft.assertNotEquals(actual_url, expected_url);
	System.out.println("i am in dws");
	
	WebElement excellent = driver.findElement(By.id("pollanswers-1"));
	excellent.click();
	
	
	//METHOD 5
	soft.assertTrue(excellent.isSelected(),"Excellent radio button is not selected");
	
	
	//METHOD 6
	//soft.assertFalse(excellent.isSelected(),"Excellent radio button is selected");
	System.out.println("Excellent radio button is not selected");
	
	
	//METHOD 7
	soft.assertAll();
	
	
	}
	

}
