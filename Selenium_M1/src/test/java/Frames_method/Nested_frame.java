package Frames_method;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Nested_frame {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui/frames/nested?sublist=1");
		//WebElement frame1 = driver.findElement(By.xpath("//iframe[@class='w-full h-96']"));
		driver.switchTo().frame(0);
		driver.switchTo().frame(1);
		Thread.sleep(3000);
		driver.findElement(By.id("email")).sendKeys("Admin@gmail.com");
		

	}

}
