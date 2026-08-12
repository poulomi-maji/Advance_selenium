package javascript_executor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Zoom_action {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://in.puma.com/in/en?utm_source");
		Thread.sleep(2000);
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("document.body.style.zoom = '500%'");
		Thread.sleep(2000);
		js.executeScript("document.body.style.zoom = '100%'");
		Thread.sleep(2000);
		driver.navigate().to("https://www.bmw.in/en/index.html");
		Thread.sleep(5000);
		
		//heightlight
		WebElement text = driver.findElement(By.xpath("//h3[contains(text(),'Find a new car.')]"));
		js.executeScript("arguments[0].style.border='10px solid blue'", text);
		

	}

}
