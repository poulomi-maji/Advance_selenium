package dataProvider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class UsingDataProvider {
	WebDriver driver;
	@Test
	public void launch() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");	
	}
	@Test(dataProvider = "loginDataProvider" )
	public void login(String username, String password) throws InterruptedException {
		Thread.sleep(2000);
		driver.findElement(By.name("username")).sendKeys(username);
		driver.findElement(By.name("password")).sendKeys(password);
		driver.findElement(By.xpath("//button[text()=' Login ']")).click();
	}
	
	@Test
	public void tearDown() {
		driver.quit();
	}
	
	@DataProvider(name = "loginDataProvider")
	public Object[][] loginData() {
		
		Object data[][] = {
				
				{"Admin5785","admin123"},
				{"", ""},
				{"", "abc123"},
				{"pqr", "pqr123"},
				{"admin123", "admin123"},			
		};
		
		return data;
		
	
		
		
	}

}
