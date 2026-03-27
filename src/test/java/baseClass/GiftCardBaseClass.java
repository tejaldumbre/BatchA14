//Conditions
//Create base class(precondition ,postcondition ,login and logout)
//TestCase-1 
//Open the browser 
//Maximize
//Enter into dws page 
//Verify the page by using url
//login 


package baseClass;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import org.testng.Assert;

public class GiftCardBaseClass {
	
	protected WebDriver driver; 
	
	@BeforeClass
	public void openchrome() {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		
		 String actualUrl = driver.getCurrentUrl();

	        Assert.assertEquals(actualUrl,
	                "https://demowebshop.tricentis.com/",
	                "URL is not matching");
	}
	
	@BeforeMethod
	public void login() {      
		
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("vaishnaiskande@gmail.com");

		driver.findElement(By.id("Password")).sendKeys("vaishna");

		driver.findElement(By.xpath("//input[@value='Log in']")).click();
			
	}
	
	 @AfterMethod
	    public void logout() {

	        driver.findElement(By.linkText("Log out")).click();
	    }
}
