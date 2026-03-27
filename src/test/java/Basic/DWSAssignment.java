package Basic;

import static org.testng.Assert.fail;



import java.time.Duration;

import java.util.List;

import java.util.Set;



import org.openqa.selenium.By;

import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.Keys;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.interactions.Actions;

import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.support.ui.Select;

import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.annotations.AfterClass;

import org.testng.annotations.AfterMethod;

import org.testng.annotations.BeforeClass;

import org.testng.annotations.BeforeMethod;

import org.testng.annotations.Test;

public class DWSAssignment {
	WebDriver driver ;
	Actions act ;
	Select sel ;
	JavascriptExecutor js ;
	String parentHandle ;
	WebDriverWait wait ;

	@BeforeClass
	public void beforeClass() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		act = new Actions(driver);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		js = (JavascriptExecutor) driver;
		driver.get("https://demowebshop.tricentis.com/");
		parentHandle = driver.getWindowHandle();

	}

	@BeforeMethod
	public void beforeMethod() {
		if (!(driver.getCurrentUrl().contains("demowebshop"))) {
			fail("Url not matched !");

		}
		driver.findElement(By.xpath("//a[.='Log in']")).click();
		driver.findElement(By.id("Email")).sendKeys("ramesh333@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("ramesh@123K");
		//driver.findElement(By.id("RememberMe")).click();
		driver.findElement(By.xpath("(//div[@class='buttons'])[3]//input")).click();
	}

	

	@Test(priority = 0)

	public void testCase1() {
		WebElement giftCard = driver.findElement(By.xpath("(//input[@value='Add to cart'])[1]"));

		act.scrollToElement(giftCard).perform();

		giftCard.click();

		driver.findElement(By.className("recipient-name")).sendKeys("saaniketD");

		driver.findElement(By.className("recipient-email")).sendKeys("aniketdeshmukh@gmail.com");

		driver.findElement(By.className("qty-input")).clear();

		driver.findElement(By.className("qty-input")).sendKeys("2");

		driver.findElement(By.id("add-to-cart-button-2")).click();

		act.keyDown(Keys.PAGE_UP).keyUp(Keys.PAGE_UP).perform();
		
		driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();

		if (!(driver.findElement(By.xpath("//td[@class='product']")).isDisplayed())) {

			fail("Product is not added !");
		}

		driver.findElement(By.name("removefromcart")).click();
		
		driver.findElement(By.name("updatecart")).click();
	}

	@Test(priority = 1)
	
	public void testCase2() throws InterruptedException {
		
		act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).keyUp(Keys.PAGE_DOWN).perform();

		List<WebElement> links = driver.findElements(By.xpath("//div[@class='footer-menu-wrapper']//div[4]//ul//li//a"));

		for (WebElement webElement : links) {
			if (driver.getCurrentUrl().contains("rss")) {

				driver.navigate().back();

				Thread.sleep(500);
			}
			webElement.click();
			Thread.sleep(500);
		}

		
		Set<String> allHandles = driver.getWindowHandles();

		for (String string : allHandles) {

			driver.switchTo().window(string);
			
			if (driver.getTitle().contains("Facebook")) {

				driver.findElement(By.xpath("//div[@aria-label='Create new account']")).click();

				allHandles = driver.getWindowHandles();

				for (String string2 : allHandles) {
					
					driver.switchTo().window(string2);

					if (driver.getCurrentUrl().contains("logged_out_dialog")) {
						
						driver.findElement(By.id("_R_1cl2p4jikacppb6amH1_")).sendKeys("Ramesh");

						driver.findElement(By.id("_R_1kl2p4jikacppb6amH1_")).sendKeys("Kumar");

						WebElement day = driver.findElement(By.xpath("//span[text()='Day']/../..//div//div"));

						day.click();

						driver.findElement(By.xpath("//div[text()='3']")).click();

						WebElement month = driver.findElement(By.xpath("//span[text()='Month']/..//div"));

						month.click();

						js.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(By.xpath("//div[text()='May']")));

						driver.findElement(By.xpath("//div[text()='May']")).click();

						WebElement year = driver.findElement(By.xpath("//span[text()='Year']/../..//div//div"));

						year.click();

						js.executeScript("arguments[0].scrollIntoView(false);", driver.findElement(By.xpath("//div[text()='2003']")));

						driver.findElement(By.xpath("//div[text()='2003']")).click();

						act.keyDown(Keys.PAGE_DOWN).keyUp(Keys.PAGE_DOWN).perform();

						Thread.sleep(1000);

						driver.findElement(By.xpath("//span[text()='Select your gender']/..//div")).click();
						
						driver.findElement(By.xpath("//div[text()='Male']/../../../..//div//div//div//div")).click();

						driver.findElement(By.id("_R_6ad8p4jikacppb6amH1_")).sendKeys("9876543210");

						driver.findElement(By.xpath("//input[@type='password']")).sendKeys("ramesh@123K");
						
						break;
					}
				}
				break;
			}		
		}
	}

	@Test(priority = 2)

	public void testCase3() throws InterruptedException {

		

		act.keyDown(Keys.CONTROL).click(driver.findElement(By.xpath("(//a[contains(text(),'Digital downloads')])[1]"))).keyUp(Keys.CONTROL).perform();

		

		Set<String> allHandles = driver.getWindowHandles();

		

		for (String string : allHandles) {

			driver.switchTo().window(string);
			
			if (driver.getCurrentUrl().contains("digital-downloads")) {

				List<WebElement> allElements = driver.findElements(By.xpath("//div[@class='add-info']//div[2]"));

				for (WebElement ele : allElements) {

					ele.click();

					Thread.sleep(500);

				}

				driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();

				List<WebElement> prices = driver.findElements(By.xpath("//span[@class='product-subtotal']"));

				List<WebElement> checkBox = driver.findElements(By.xpath("//input[@name='removefromcart']"));

				double maxPrice = 0.0;

				int index = 0;

				for (int i = 0; i < prices.size(); i++) {

					String currPrice = prices.get(i).getText().replace("$", "");

					double currPri = Double.parseDouble(currPrice);

//					System.out.println(prices.get(i).getText());

					if (currPri > maxPrice) {

						maxPrice = currPri;

						index = i;
					}
				}
				
				checkBox.get(index).click();
				driver.findElement(By.name("updatecart")).click();
				if (driver.getPageSource().contains(maxPrice+"")) {

					fail("Max Price Product is not removed !");
				}
			}
		}
	}

	@AfterMethod
	public void afterMethod() {
		driver.switchTo().window(parentHandle);
		driver.findElement(By.className("ico-logout")).click();
	}

	@AfterClass
	public void afterClass() {

	driver.quit();
	}
}