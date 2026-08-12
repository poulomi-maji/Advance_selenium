package screenshot_execution;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Webpage_screenshot {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://baskinrobbinsindia.com/");
		//explicitly downcasting
		WebElement ham = driver.findElement(By.xpath("//img[@class='hamburger-icon']"));
		//take the screenshot
		File temp = ham.getScreenshotAs(OutputType.FILE);
		//create permanent location
		File perm = new File("./errorshots/hamburger1.png");
		//copy the screenshot
		FileHandler.copy(temp, perm);
		System.out.println("screenshot has been taken");
		driver.quit();

	}

}
