package Assertion;

import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class RealTimeAssertionAssignment3 {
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
		WebElement gift=driver.findElement(By.xpath("(//input[@value='Add to cart'])[1]"));
		gift.click();
		Thread.sleep(1000);
		driver.findElement(By.name("giftcard_2.RecipientName")).sendKeys("aarti");
		driver.findElement(By.name("giftcard_2.RecipientEmail")).sendKeys("aarti@gmail.com");
		driver.findElement(By.id("add-to-cart-button-2")).click();
		WebElement sCart=driver.findElement(By.xpath("//span[contains(text(),'Shopping cart')]"));
		sCart.click();
		WebElement remove=driver.findElement(By.xpath("//input[@name='removefromcart']"));
		remove.click();
		
		
		assertTrue(remove.isSelected()," it not remove ");
		System.out.println(" successfully removed");
		WebElement update=driver.findElement(By.name("updatecart"));
		update.click();
		driver.findElement(By.linkText("Log out")).click();
		driver.close();
		}
}