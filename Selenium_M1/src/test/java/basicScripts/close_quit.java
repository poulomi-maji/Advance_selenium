package basicScripts;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class close_quit {
	public static void main(String[] args) throws InterruptedException, MalformedURLException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/link?sublist=0");
		Thread.sleep(9000);
//		driver.navigate().to("https://www.google.com");
//		URL url = new URL("https://www.facebook.com");
//		driver.navigate().to(url);
//		driver.navigate().refresh();
		driver.findElement(By.partialLinkText("Cancellation & Returns  ")).click();
		 Thread.sleep(2000);
		 driver.quit();
	}

}
