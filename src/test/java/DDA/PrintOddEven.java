package DDA;
import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.*;
import org.testng.annotations.Test;

public class PrintOddEven {

@Test
public void checkNumber() throws Exception {

FileInputStream fis = new FileInputStream("C:\\Automation\\PrintOddEven.xlsx");

Workbook wb = WorkbookFactory.create(fis);

Sheet sh = wb.getSheet("Sheet1");

int rows = sh.getPhysicalNumberOfRows();

	for(int i=0;i<rows;i++)
	{
		String value = sh.getRow(i).getCell(0).toString();

		int num = Integer.parseInt(value);

		// Odd Even
		if(num%2==0)
		{
			System.out.println(num + " Is Even");
		}
		else
		{
			System.out.println(num + " Is Odd");
		}

		// Prime
		int count=0;

		for(int j=1;j<=num;j++)
		{
			if(num%j==0)
			{
				count++;
			}
		}

		if(count==2)
		{
			System.out.println(num + " Is Prime");
		}

		System.out.println("------");
	}

	}
	}