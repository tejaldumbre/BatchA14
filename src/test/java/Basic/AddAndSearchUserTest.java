//package Basic;

//import java.time.Duration;

//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.Select;
//import org.testng.annotations.Test;
//public class AdminHRM {
	
//	@Test
//	public void login() throws InterruptedException {
		
//		WebDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	
//		driver.findElement(By.name("username")).sendKeys("Admin");
//		driver.findElement(By.cssSelector(".oxd-input.oxd-input--active")).sendKeys("admin123");
//		driver.findElement(By.cssSelector(".oxd-button.oxd-button--medium.oxd-button--main.orangehrm-login-button")).click();
	
		
//		driver.findElement(By.cssSelector(".oxd-text.oxd-text--span.oxd-main-menu-item--name")).click();

//		driver.findElement(By.cssSelector(".oxd-button.oxd-button--medium.oxd-button--secondary")).click();

//		driver.findElement(By.cssSelector(".oxd-icon.bi-caret-down-fill.oxd-select-text--arrow")).click();

//		WebElement single = driver.findElement(By.cssSelector(".oxd-select-text-input"));
	
//		Select sel = new Select(single);
//		sel.selectByVisibleText("Admin");
//		Thread.sleep(2000);

//	}

//}


package Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddAndSearchUserTest {

    @Test
    public void addAndVerifyUser() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        String username = "sakshi123";

        
        driver.get("https://opensource-demo.orangehrmlive.com/");

        
        driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.cssSelector(".oxd-input.oxd-input--active")).sendKeys("admin123");
		driver.findElement(By.cssSelector(".oxd-button.oxd-button--medium.oxd-button--main.orangehrm-login-button")).click();

        Thread.sleep(3000);

        
        driver.findElement(By.xpath("//span[text()='Admin']")).click();
        Thread.sleep(2000);

        
        driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();
        Thread.sleep(2000);

        
        driver.findElement(By.xpath("//label[text()='User Role']/../following-sibling::div//div[contains(@class,'select-text')]")).click();
        driver.findElement(By.xpath("//div[@role='listbox']//span[text()='Admin']")).click();

       
        driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("a");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//div[@role='listbox']//span")).click();

      
        driver.findElement(By.xpath("//label[text()='Status']/../following-sibling::div//div[contains(@class,'select-text')]")).click();
        driver.findElement(By.xpath("//div[@role='listbox']//span[text()='Enabled']")).click();

       
        driver.findElement(By.xpath("//label[text()='Username']/../following-sibling::div//input")).sendKeys(username);

      
        driver.findElement(By.xpath("(//input[@type='password'])[1]")).sendKeys("Sakshi@123");

        
        driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys("Sakshi@123");

        driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();

        Thread.sleep(3000);
       
        driver.findElement(By.xpath("//span[text()='Admin']")).click();
        Thread.sleep(2000);

        driver.findElement(By.xpath("//label[text()='Username']/../following-sibling::div//input")).sendKeys(username);

        driver.findElement(By.xpath("//button[normalize-space()='Search']")).click();

        Thread.sleep(2000);

        WebElement resultUser = driver.findElement(By.xpath("(//div[@role='row']//div[2])[1]"));

        String actualUser = resultUser.getText();

        Assert.assertEquals(actualUser, username, "User not added successfully!");

        System.out.println("User added and verified successfully: " + actualUser);

        driver.quit();
    }
}
