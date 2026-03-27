package Listeners;

import static org.testng.Assert.fail;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.crm.listeners.Sample.class)

public class DashBoard {
	
	@Test(priority = 0)
	public void main1(){
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://chennaisuperkings.com/");
		driver.close();
		System.out.println("I am main1");
		fail();
		
	}
	
	
	@Test(priority = 1)
	public void main2(){
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://mumbaiindians.com/");
		driver.close();
		System.out.println("I am main2");
		fail();
		
	}
	
	@Test(priority = 2)
	public void main3(){
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://royalchallengers.com/");
		driver.close();
		System.out.println("I am main");
		fail();
		
	}

}
