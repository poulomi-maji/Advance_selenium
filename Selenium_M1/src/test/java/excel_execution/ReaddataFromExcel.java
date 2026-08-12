package excel_execution;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class ReaddataFromExcel {
	
	@Test
	public void readData() throws IOException {
		//phisical file path 
		FileInputStream fis = new FileInputStream("C:\\Users\\lenovo\\Desktop\\New folder\\Selenium_M1\\Property File\\DDT.xlsx");
		//open excel in read mode 
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		//take control of the sheet
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		//control of row
		XSSFRow row = sheet.getRow(1);
		//control of cell
		XSSFCell cell = row.getCell(0);
		//fetch the cell value
		String data = cell.getStringCellValue();
		System.out.println(data);
		
		workbook.close();
		fis.close();
	}
	
}
