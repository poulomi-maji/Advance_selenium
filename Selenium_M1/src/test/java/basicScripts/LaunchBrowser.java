package basicScripts;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class LaunchBrowser {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		//driver.findElement(By.id("vote-poll-1")).click();
//	
//		String url = driver.getCurrentUrl();
//		System.out.println(url);
//		//System.out.println(driver.getPageSource());
//		System.out.println(driver.getTitle());
		System.out.println("===============================");
		System.out.println(driver.getWindowHandle());
		driver.findElement(By.linkText("Google+")).click();
		System.out.println(driver.getWindowHandles());
		driver.findElement(By.xpath(""));
		
		
		//driver.close();
	}

}
