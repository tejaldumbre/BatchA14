package Assertion;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class RealTimeAssertionAssignment2 
{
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
		WebElement digital=driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]"));
		digital.click();
		Thread.sleep(1000);
		WebElement add1=driver.findElement(By.xpath("(//input[@value='Add to cart'])[1]"));
		add1.click();
		Thread.sleep(1000);
		WebElement add2=driver.findElement(By.xpath("(//input[@value='Add to cart'])[2]"));
		add2.click();
		Thread.sleep(1000);
		WebElement add3=driver.findElement(By.xpath("(//input[@value='Add to cart'])[3]"));
		add3.click();
		WebElement sCart=driver.findElement(By.xpath("//span[contains(text(),'Shopping cart')]"));
		sCart.click();
		WebElement high=driver.findElement(By.xpath("(//input[@name='removefromcart'])[2]"));
		high.click();
		
		assertTrue(high.isSelected()," is not removed");
		System.out.println(" it is successfully remove");
		WebElement update=driver.findElement(By.name("updatecart"));
		update.click();
	
		driver.findElement(By.linkText("Log out")).click();
		driver.close();
	}
}