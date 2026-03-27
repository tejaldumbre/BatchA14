package DDA;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class RealTimeProperties { 
	
	public static WebDriver driver;
	
	@Test
	
	public void login() throws IOException  {
		
		Properties prop = new Properties();
		
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\Configuration.properties");
		
		prop.load(fis);
		
		String Browser = prop.getProperty("browser");	
	}

}
