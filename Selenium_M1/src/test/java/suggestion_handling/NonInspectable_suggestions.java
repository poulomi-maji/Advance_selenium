package suggestion_handling;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class NonInspectable_suggestions {
	
	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://demoapps.qspiders.com/ui/dropdown?sublist=0");
	WebElement code = driver.findElement(By.xpath("//select[@id='country_code']"));
	Select s = new Select(code);
	//s.selectByIndex(3);
	//s.selectByValue("+44");
	s.selectByVisibleText("+92");
	WebElement drop1 = driver.findElement(By.xpath("//select[@id='select3']"));
	Select s1 = new Select(drop1);
	s1.selectByIndex(7);
	List<WebElement> op = s1.getOptions();
			for (WebElement o : op) {
				System.out.println(o.getText());
				
			}
	System.out.println(s1.isMultiple());
//	WebElement drop2 = driver.findElement(By.xpath("//select[@id='select5']"));
//	Select s2 = new Select(drop2);
//	s2.selectByVisibleText("Himachal Pradesh");
	driver.quit();
	}
	

}