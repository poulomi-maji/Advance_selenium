package basicScripts;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webelements_methods {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =  new ChromeDriver();
		driver.manage().window().maximize();
//		driver.get("https://www.amazon.com/");
//		Thread.sleep(5000);
//		WebElement S = driver.findElement(By.id("twotabsearchtextbox"));
//		S.sendKeys("iphone 17 pro");
//		Thread.sleep(1000);
//		//clear
//		S.clear();
		
		driver.get("https://www.shoppersstack.com/user-signin");
		Thread.sleep(20000);
		WebElement a = driver.findElement(By.id("Login"));
		String atr = a.getAttribute("style");
		System.out.println(atr);
		System.out.println(a.getCssValue("background"));
		System.out.println(a.getTagName());
		System.out.println(a.getSize().getHeight());
		System.out.println(a.getLocation().getX());
		Rectangle r = a.getRect();
		System.out.println(a.isDisplayed());
		System.out.println(a.isEnabled());
		System.out.println(a.isSelected());

		
		

	}

}
