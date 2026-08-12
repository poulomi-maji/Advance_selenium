package OrangeHRM;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import property__File.ReadDataFromPropertyFile;

public class BaseClass {
	public static WebDriver driver;
	ReadDataFromPropertyFile p;
	@BeforeSuite
	public void precondition() {
		System.out.println("==pre conditions==");
	}
	
	@BeforeTest
	public void db() {
		System.out.println("==database connection===");
	}
	
	@BeforeClass
	public void launchBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	
	@BeforeMethod
	public void login() throws IOException {
		p = new ReadDataFromPropertyFile();
		String user = p.getData("username");
		String pwd = p.getData("password");
		driver.findElement(By.name("username")).sendKeys(user);
		driver.findElement(By.name("password")).sendKeys(pwd);
		driver.findElement(By.xpath("//button[text()=' Login ']")).click();
	}
	
	@AfterMethod
	public void logout() {
		driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
		driver.findElement(By.linkText("Logout")).click();
	}
	
	@AfterClass
	public void closeBrowser() {
		driver.quit();
	}
	
	@AfterTest
	public void closedb() {
		System.out.println("==close database==");
	}
	
	@AfterSuite
	public void postcon() {
		System.out.println("==post condition===");
	}

}
