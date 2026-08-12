package OrangeHRM;

import java.util.Random;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AddEmployeeTest extends BaseClass {

	@Test
	public void pim() throws InterruptedException {
		Random random = new Random();
		int r_num = random.nextInt(100);
		String r_email = "poulomi"+ r_num + "@gmail.com";
	
		
		Thread.sleep(4000);
		driver.findElement(By.xpath("//span[text()='PIM']")).click();
		driver.findElement(By.linkText("Add Employee")).click();
		driver.findElement(By.name("firstName")).sendKeys("ty"+r_num);
		driver.findElement(By.name("lastName")).sendKeys("Qsp12");
		driver.findElement(By.xpath("//button[text()=' Save ']")).click();
		String header = driver.findElement(By.xpath("//h6[text()='ty Qsp']")).getText();
//		if (header.contains("ty")) {
//			
//			System.out.println("verify successfully");
//		} 
//		else {
//			System.out.println("not verified");
//		}
//		
		Assert.assertEquals(header, "ty Qsp");
		SoftAssert s = new SoftAssert();
		s.assertEquals(header, "ty Qsp");
		s.assertAll();
		
	}
	

}
