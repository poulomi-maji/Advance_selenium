package javascript_executor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_disableElement {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.oracle.com/java/technologies/javase-jdk26-doc-downloads.html");
		Thread.sleep(2000);
		driver.findElement(By.linkText("jdk-26.0.1_doc-all.zip")).click();
		Thread.sleep(2000);
		WebElement button = driver.findElement(By.linkText("Download jdk-26.0.1_doc-all.zip"));
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		jse.executeScript("arguments[0].value='female'", button);

	}

}
