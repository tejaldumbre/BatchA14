package Basic;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestCase1 {
	
	@Test
	public void main() {
		 
		// open the browser
		WebDriver driver = new ChromeDriver();
		
		// maximize the browser
		driver.manage().window().maximize();
		
		// provide impilicite wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		// enter into web page
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//  send the values into the username, password and click on login button using xpath ('type' attribute)
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		// click on apply leave button , check button is enabled or not using "isEnabled" method and click on that either fail it using the kryword"fail"
		WebElement applyLeave = driver.findElement(By.xpath("//button[@title='Apply Leave']"));
		if(applyLeave.isEnabled()) {
			applyLeave.click();
		}
		else {
			driver.close();
			fail("Apply Leave button is disable and that is a defect");
		}
		driver.close();
		
	}

}
