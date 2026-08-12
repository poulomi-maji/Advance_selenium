
package popup;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Child {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.shoppersstack.com/products_page/62");
		driver.findElement(By.id("compare")).click();
		String parentId = driver.getWindowHandle();
		System.out.println(parentId);
		
		Set<String> allID = driver.getWindowHandles();
		System.out.println(allID);
		allID.remove(parentId);
		System.out.println(allID);
		
		for (String id : allID) {
			driver.switchTo().window(id);
			Thread.sleep(2000);
			driver.close();
			}
		
		driver.switchTo().window(parentId);
		driver.close();
	}

}
