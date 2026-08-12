package Synchronaization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class thread_implimentation {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		//Thread.sleep(800);
		driver.findElement(By.id("name")).sendKeys("Poulomi");
		//Thread.sleep(1000);
		driver.findElement(By.id("email")).sendKeys("poulomi123@qsp.in");
		//Thread.sleep(1000);
		driver.findElement(By.id("password")).sendKeys("123");
		//Thread.sleep(1000);
		driver.findElement(By.xpath("//button[.='Register']")).submit();
		driver.close();

	}

}
