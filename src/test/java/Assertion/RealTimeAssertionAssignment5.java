package Assertion;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class RealTimeAssertionAssignment5 {
	@Test
	public void main() throws InterruptedException
	{    
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
	    driver.get("https://demowebshop.tricentis.com/");
	    //String parent=driver.getWindowHandle();
	    driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("tejaldumbre@gmail.com");
		driver.findElement(By.name("Password")).sendKeys("tejal");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[contains(text(),'Gift Cards')]")).click();
        driver.findElement(By.xpath("(//input[@value='Add to cart'])[1]")).click();
        Thread.sleep(1000);
        driver.findElement(By.id("giftcard_1_RecipientName")).sendKeys("tejal");
        driver.findElement(By.id("giftcard_1_RecipientEmail")).sendKeys("tejal123@gamil.com");
        driver.findElement(By.id("add-to-cart-button-1")).click();
        Thread.sleep(1000);
		driver.findElement(By.xpath("//a[contains(text(),'Gift Cards')]")).click();
        driver.findElement(By.xpath("(//input[@value='Add to cart'])[2]")).click();
        Thread.sleep(1000);
        driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("tejal");
        driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("tejal123@gamil.com");
        driver.findElement(By.id("add-to-cart-button-2")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//a[contains(text(),'Gift Cards')]")).click();
        driver.findElement(By.xpath("(//input[@value='Add to cart'])[3]")).click();
        Thread.sleep(1000);
        driver.findElement(By.id("giftcard_3_RecipientName")).sendKeys("tejal");
        //driver.findElement(By.id("giftcard_3_RecipientEmail")).sendKeys("aarti@gamil.com");
        driver.findElement(By.id("add-to-cart-button-3")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//a[contains(text(),'Gift Cards')]")).click();
        driver.findElement(By.xpath("(//input[@value='Add to cart'])[4]")).click();
        Thread.sleep(1000);
        driver.findElement(By.id("giftcard_4_RecipientName")).sendKeys("aarti");
        driver.findElement(By.id("add-to-cart-button-4")).click();
        Thread.sleep(1000);
        WebElement sCart=driver.findElement(By.xpath("//span[contains(text(),'Shopping cart')]"));
		sCart.click();
		WebElement remove1=driver.findElement(By.xpath("(//input[@name='removefromcart'])[1]"));
		remove1.click();
		assertTrue(remove1.isSelected()," not removed");
		System.out.println("first gift card removed");
		WebElement remove2=driver.findElement(By.xpath("(//input[@name='removefromcart'])[2]"));
		remove2.click();
		
		
		assertTrue(remove2.isSelected()," not removed");
		System.out.println(" second gift card removed");
		WebElement remove3=driver.findElement(By.xpath("(//input[@name='removefromcart'])[3]"));
		remove3.click();
		
		
		assertTrue(remove3.isSelected()," not removed");
		System.out.println("third gift card removed");
		WebElement remove4=driver.findElement(By.xpath("(//input[@name='removefromcart'])[4]"));
		remove4.click();
		
		
		assertTrue(remove4.isSelected()," not removed");
		System.out.println("fourth gift card removed");
		WebElement update=driver.findElement(By.name("updatecart"));
		update.click();
		driver.findElement(By.linkText("Log out")).click();
		driver.close();
	}
}