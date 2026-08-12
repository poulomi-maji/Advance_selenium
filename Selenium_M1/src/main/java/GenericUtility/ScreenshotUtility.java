package GenericUtility;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtility {
	
	public static String captureScreenshot(WebDriver driver,String shots) throws IOException {
		
		Date date = new Date();
		SimpleDateFormat sd = new SimpleDateFormat("dd-MM-yyyy_HH-mm");
		String timeStamp = sd.format(date);
		TakesScreenshot tks = (TakesScreenshot)driver;
		File temp = tks.getScreenshotAs(OutputType.FILE);
		String path = "./errorshots/"+shots+"_"+timeStamp+".png";
		File perm = new File(path);
		FileHandler.copy(temp, perm);
		return path;
		
	}
}
