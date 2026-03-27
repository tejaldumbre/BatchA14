// Passes the single data

package DDA;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class Parameterization {
	
	public static WebDriver driver;
	
	@Parameters({"browser", "url", "username", "password"})
		
	@Test
	public void main1(String browser, String url, String username, String password) {
	
	if(browser.equalsIgnoreCase(browser)) {
		driver = new ChromeDriver();
		
	}
	else if(browser.equalsIgnoreCase("edge")) {
		driver = new EdgeDriver();
	}
	else if(browser.equalsIgnoreCase("firefox")) {
		driver = new FirefoxDriver();
	}
	
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://demowebshop.tricentis.com");
	driver.findElement(By.className("ico-login")).click();
	driver.findElement(By.id("Email")).sendKeys("samruddhi1345@gmail.com");
	driver.findElement(By.name("Password")).sendKeys("sam123");
	driver.findElement(By.cssSelector(".button-1.login-button")).click();
	driver.quit();
}
}
