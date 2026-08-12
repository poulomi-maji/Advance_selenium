package ListnerPractice;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;


public class ListnerUtility  implements ITestListener {
		public void onTestStart(ITestResult result) {
			System.out.println("===Test started===" + result.getName());
		}
		public void onTestSuccess(ITestResult result) {
			System.out.println("===Test Sucess===" + result.getName());
		}
		public void onTestFailure(ITestResult result) {
			System.out.println("===Test Failure===" + result.getName());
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



