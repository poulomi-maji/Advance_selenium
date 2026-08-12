package excel_execution;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class Excel {
	
	@Test
	public void getData() throws IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\lenovo\\Desktop\\New folder\\Selenium_M1\\Property File\\DDT.xlsx");
		//open excel in read mode 
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		String data = workbook.getSheet("Sheet1").getRow(0).getCell(1).getStringCellValue();
		System.out.println(data);
		workbook.close();
		fis.close();
		
		
	}

}
