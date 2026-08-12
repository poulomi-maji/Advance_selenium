package GenericUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	String path = System.getProperty("user.dir")+"./Property File/DDT.xlsx";
	public String excelData(String Sheet, int row, int cell) throws IOException {		
	FileInputStream fis  = new FileInputStream(path);
	XSSFWorkbook workbook = new XSSFWorkbook(fis);
	String data = workbook.getSheet(Sheet).getRow(row).getCell(cell).getStringCellValue();
	return data;
	}
}
