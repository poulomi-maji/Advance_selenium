package pom_execution;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;


public class RunnerOrange {
	WebDriver driver;
	OrangeLoginPOM op;
	
	@Test(priority = 1)
	public void launchBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	
	@Test
	public void login() {
		op = new OrangeLoginPOM(driver);
		op.getUser();
		op.getPwd();
		op.getLgnBtn();
//		driver.findElement(By.name("username")).sendKeys("Admin");
//		driver.findElement(By.name("password")).sendKeys("admin123");
//		driver.findElement(By.xpath("//button[.=' Login ']")).click();
		System.out.println("==successful login==");
	}
	
	@Test(priority = 2)
	public void verification() {
		String txt = driver.findElement(By.xpath("//h6[.='Dashboard']")).getText();
//		SoftAssert s = new SoftAssert();
//		s.assertEquals(txt, "Dashboard", "sucessfully verified");
//		s.assertAll();
		Assert.assertEquals(txt, "Dashboard");
		System.out.println("==verified==");
		
	}
	
	@Test(priority = 3)
	public void logout() {
		driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
		driver.findElement(By.linkText("Logout")).click();
	}
	
	@Test(priority = 4)
	public void closeBrowser() {
		driver.quit();
	}

}
