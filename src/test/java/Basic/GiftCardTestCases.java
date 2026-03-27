//Scroll down 
//Click 25$ gift cart
//Fill all the gift cart details
//Change the quantity to 2 
//Click add to cart 
//Verify the 25$ gift cart which is added successfully in shopping cart 
//Logout 
//Close

package Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import baseClass.GiftCardBaseClass;

public class GiftCardTestCases extends GiftCardBaseClass {

	@Test
	public void addGiftCard() {
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
		
		driver.findElement(By.linkText("$25 Virtual Gift Card")).click();

        driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("Rahul");

        driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("rahul123@gmail.com");

        driver.findElement(By.id("giftcard_2_SenderName")).sendKeys("");

        driver.findElement(By.id("giftcard_2_SenderEmail")).sendKeys("tejal@gmail.com");

        driver.findElement(By.id("giftcard_2_Message")).sendKeys("Happy Birthday");

        driver.findElement(By.className("qty-input")).clear();

        driver.findElement(By.className("qty-input")).sendKeys("2");

        driver.findElement(By.id("add-to-cart-button-2")).click();

        String message = driver.findElement(By.className("content")).getText();

        Assert.assertTrue(message.contains("The product has been added to your shopping cart"));

        driver.findElement(By.linkText("Shopping cart")).click();

        String product = driver.findElement(By.linkText("$25 Virtual Gift Card")).getText();

        Assert.assertEquals(product, "$25 Virtual Gift Card");
    }

    @AfterClass
    public void closeBrowser() {

        driver.quit();
    }
}
		
	
		

