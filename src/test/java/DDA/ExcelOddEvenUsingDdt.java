package DDA;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ExcelOddEvenUsingDdt {
	
	@Test
	public void checkNumber() throws Exception {
		
		FileInputStream fis = new FileInputStream("D:\\M78\\Automation\\PriOddEvenPrime.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		
		//int rows 
		
		
	}

}
