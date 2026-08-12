package excel_execution;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class ReadMultipleDataFromExcel {
	
	@Test 
	public void multipleData() throws IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\lenovo\\Desktop\\New folder\\Selenium_M1\\Property File\\DDT.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		XSSFSheet sheet = workbook.getSheet("sheet1");
		int lastrowcount = sheet.getLastRowNum();
	//	System.out.println(lastrowcount); //6
		for(int i = 0; i<=lastrowcount; i++) {
			XSSFRow row = sheet.getRow(i);
			int lastcellcount = row.getLastCellNum();
			for(int j = 0; j<lastcellcount; j++) {
				XSSFCell cell = row.getCell(j);
				 System.out.print(cell.toString() + "\t"); 
			}		
			  System.out.println(); 
		}	
		workbook.close();
		fis.close();
	}
}
