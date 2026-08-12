package basicScripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class paytmFlights {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://tickets.paytm.com/");
		driver.findElement(By.xpath("//span[@id='srcCode']")).click();
		driver.findElement(By.xpath("//div[text()='Delhi']")).click();
		driver.findElement(By.xpath("//span[@id='destCode']")).click();
		driver.findElement(By.xpath("//div[text()='Bangkok']")).click();
	}

}
