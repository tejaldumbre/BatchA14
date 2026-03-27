package DDA;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderAndDDTEasyWay {
	@DataProvider(name="dwslogin")
	public Object[][] sender() throws EncryptedDocumentException, IOException{
		FileInputStream fis=new FileInputStream("D:\\M78\\Automation\\ReadFromExcel.xlsx");
		Workbook wb= WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		int row = sh.getPhysicalNumberOfRows();
		int colom = sh.getRow(0).getPhysicalNumberOfCells();
		System.out.println(row+"==="+colom);
		Object[][]obj=new Object[row][colom];
		for(int i=0;i<row;i++) {
			for(int j=0;j<colom;j++) {
				obj[i][j]=sh.getRow(i).getCell(j).toString();
			}
		}
		return obj;	
	}
	
	@Test(dataProvider="dwslogin")
	public void reciever(String username,String password) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		 driver.findElement(By.className("ico-login")).click();
	     driver.findElement(By.id("Email")).sendKeys(username);
	     driver.findElement(By.name("Password")).sendKeys(password);
	     driver.findElement(By.cssSelector(".button-1.login-button")).click();

	     Thread.sleep(3000);
	     driver.close();
	}
	
}