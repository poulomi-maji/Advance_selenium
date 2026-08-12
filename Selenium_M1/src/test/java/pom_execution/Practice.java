package pom_execution;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Practice {
	DemoQspPOM dp;
	@Test 
	public void testCase() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		dp = new DemoQspPOM(driver);
//		dp.getNameTF();
		Thread.sleep(2000);
		dp.getEmailTF();	
		driver.navigate().refresh();
	//	em.sendKeys("biriyani12@gmail.com");
		dp.getPwdTF().sendKeys("admin123");
		dp.getRegisterBtn().click();
		
		
//		driver.findElement(By.id("name")).sendKeys("Admin");
//		driver.findElement(By.id("email")).sendKeys("Admin");
//		driver.findElement(By.id("password")).sendKeys("Admin");
//		driver.findElement(By.xpath("//button[.='Register']")).click();
		
		
	}

}
