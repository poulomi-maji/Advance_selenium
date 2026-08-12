package excel_execution;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class WriteDataBack {
	
	@Test
	public void writeData() throws IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\lenovo\\Desktop\\New folder\\Selenium_M1\\Property File\\DDT.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		//data entry in different sheet
		workbook.createSheet("ddt").createRow(3).createCell(2).setCellValue("PASS");
		//data entry in same sheet
		//workbook.getSheet("Sheet1").getRow(6).getCell(1).setCellValue("FAIL");
		FileOutputStream fos = new FileOutputStream("C:\\Users\\lenovo\\Desktop\\New folder\\Selenium_M1\\Property File\\DDT.xlsx");
		workbook.write(fos);
		System.out.println(" Data entered Successfully ");
		workbook.close();
		fis.close();
		fos.close();
	}

}
