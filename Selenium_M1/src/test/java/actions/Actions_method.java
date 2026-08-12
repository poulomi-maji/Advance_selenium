package actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Actions_method {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui/mouseHover?sublist=0");
		WebElement icon = driver.findElement(By.xpath("//img[@src='/assets/message-hint-nbRmWGWf.png']"));
		Actions act = new Actions(driver);
		act.moveToElement(icon).perform();
		
		driver.navigate().to("https://www.amazon.com/");
		WebElement st = driver.findElement(By.id("twotabsearchtextbox"));
		//act.moveToElement(st).contextClick().perform();
		act.contextClick(st).perform();
		//act.sc
		
		
		
	}

}
