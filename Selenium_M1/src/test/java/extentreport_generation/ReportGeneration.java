package extentreport_generation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ReportGeneration {
	
	@Test
	public void createReport() {
		
		//creating html page
		ExtentSparkReporter spark = new ExtentSparkReporter("./Reports/ExtentReports.html");
		//create report structure
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(spark);
		//create the test case
		ExtentTest test = extent.createTest("Google Test");
		//launch browser
		test.log(Status.INFO, "Test case has been started.....");
		WebDriver driver = new ChromeDriver();
		test.pass("browser launched succesfully");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.google.com");	
		WebElement search = driver.findElement(By.name("q"));
		search.sendKeys("Playwright");
		search.sendKeys(Keys.ENTER);
		test.pass("test case run succesfully");
		driver.quit();
		test.pass("browser closeed succesfully");
		extent.flush();
		
	}

}
