package ListnerPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class DemoWebshop {
	WebDriver driver;
	
	@Test(priority = 1)
	public void launch() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");	
	}
	
	@Test(priority = 2)
	public void register() {
		driver.findElement(By.linkText("Register")).click();
		driver.findElement(By.id("gender-female")).click();
		driver.findElement(By.id("FirstName")).sendKeys("Poulomi");
		driver.findElement(By.id("LastName")).sendKeys("M");
		driver.findElement(By.name("Email")).sendKeys("gcbbb.123@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("12345678");
		driver.findElement(By.id("ConfirmPassword")).sendKeys("12345678");
		driver.findElement(By.id("register-button")).click();
	}
	
	@Test(priority = 3)
	public void logout() {
		driver.findElement(By.linkText("Log out")).click();
	}
	
	@Test(priority = 4)
	public void close() {
		driver.quit();
	}

}
