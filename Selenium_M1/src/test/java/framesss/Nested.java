package framesss;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Nested {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("file:///C:/Users/lenovo/Downloads/mainFrame.html");
		driver.findElement(By.id("email")).sendKeys("p123@gmail.com");
		driver.switchTo().frame(0);
		driver.findElement(By.id("contact")).sendKeys("8879858757");
		driver.switchTo().frame("frame1");
		driver.findElement(By.id("name")).sendKeys("polo");
	}

}
