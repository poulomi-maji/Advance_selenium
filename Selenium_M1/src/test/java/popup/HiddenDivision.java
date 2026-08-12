package popup;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HiddenDivision {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.easemytrip.com/flights.html?utm_campaign=78");
		driver.findElement(By.id("ddate")).click();
		for(;;) {
			try {
				driver.findElement(By.id("frth_5_25/12/2026")).click();
				//break;
			} catch (Exception e) {
				// TODO: handle exception
			}
			driver.findElement(By.id("img2Nex")).click();
		}

	}

}
