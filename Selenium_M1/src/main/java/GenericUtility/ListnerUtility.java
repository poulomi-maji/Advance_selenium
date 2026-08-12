package GenericUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class ListnerUtility implements ITestListener {
	ExtentReports extent = ExtentManager.getReport();
	ExtentTest test;
	WebDriver driver;
	
	
	public void onTestStart(ITestResult result) {
	test = extent.createTest(result.getName());
		
	}
	public void onTestSuccess(ITestResult result) {
		System.out.println("===Test Sucess===" + result.getName());
	}
	public void onTestFailure(ITestResult result) {
		System.out.println("===Test Failure===" + result.getName());
		String path;
		try {
			ScreenshotUtility.captureScreenshot(BaseClass.driver, result.getName());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	public void onTestSkipped(ITestResult result) {
		System.out.println("===Test skipped===" + result.getName());
	}
	public void onStart(ITestContext context) {
		System.out.println("===On Start===");
	}
	public void onFinish(ITestContext context) {
		System.out.println("===On Finish===");
	}

}
