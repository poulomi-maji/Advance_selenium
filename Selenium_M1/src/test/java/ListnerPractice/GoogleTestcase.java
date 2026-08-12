package ListnerPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GoogleTestcase {
	WebDriver driver;
	@Test(priority = 1)
	public void launch() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.google.com");	
	}
	
	@Test(priority = 2)
	public void action() {
		WebElement search = driver.findElement(By.name("q"));
		search.sendKeys("Playwright");
		search.sendKeys(Keys.ENTER);		
	}
	
	@Test(priority = 3)
	public void close() {
		driver.quit();
	}
}
