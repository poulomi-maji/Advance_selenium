package screenshot_execution;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

public class ScreenshotWithDate_time {
	
	@Test
	public void captureScreenshot() throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.fb.com");
		
		//date and time
		Date date = new Date();
		SimpleDateFormat sd = new SimpleDateFormat("dd-MM-yyyy_HH-mm");
		String timeStamp = sd.format(date);
		
		TakesScreenshot tks = (TakesScreenshot)driver;
		File temp = tks.getScreenshotAs(OutputType.FILE);
		File perm = new File("./errorshots/Facebook"+"_"+timeStamp+".png");
		FileHandler.copy(temp, perm);
		driver.quit();
		 
		
		
	}

}
