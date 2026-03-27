package Assertion;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertTrue;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HardAssert {
	
	public static WebDriver driver=null;
	
	@Test
	public void main() throws InterruptedException {
		
		
		// METHOD 5
		assertNull(driver, "it doesnt contain null");
		System.out.println("it contains null");
		
		String expected_url = "https://demowebshop.tricentis.com";
	    driver = new ChromeDriver();
	    
	    // METHOD 6
	    assertNotNull(driver,"contains null");
	    System.out.println();
	    
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		
		String actual_url = driver.getCurrentUrl();
		
		
		// METHOD 1  ,compares this 2 inputs, if they are same , it gets satsfied neither throws Assertin Error
		//assertEquals(actual_url, expected_url);  
		
		
		
		// METHOD 2  ,when the inputs are not same then we go for this method, we have to use method and write the script based on secnario
		//assertNotEquals(actual_url, expected_url); 
		System.out.println(" i am in dws");
		
		
		//METHOD 3
		WebElement excellent = driver.findElement(By.id("pollanswers-1"));
		excellent.click();
		assertTrue(excellent.isSelected(), "Excellent radio button is not selected");
		
		// METHOD 4
		assertFalse(excellent.isSelected(),"Excelent radio button is selected");
		System.out.println("Excellent radio button is not selected");
		
		
		
	}

}
