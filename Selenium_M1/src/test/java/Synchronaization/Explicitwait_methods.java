package Synchronaization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Explicitwait_methods {

	public static void main(String[] args) {
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.com/");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//url checking
		wait.until(ExpectedConditions.urlContains("amazon"));
		System.out.println("====url verified====");
		
		//title checking
		wait.until(ExpectedConditions.titleContains("amazon"));
		System.out.println("==== title verified====");
		
		//element clcikable.....
		WebElement searchbtn = driver.findElement(By.id("//input[@id='nav-search-submit-button']"));
		wait.until(ExpectedConditions.elementToBeClickable(searchbtn));
		searchbtn.click();
		
		
		

	}

}
