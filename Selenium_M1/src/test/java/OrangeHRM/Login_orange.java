package OrangeHRM;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import GenericUtility.PropertyFileUtility;
import pom_execution.OrangeLoginPOM;

public class Login_orange {
	PropertyFileUtility pf;
	OrangeLoginPOM lp;
	@Test
	public void login() throws IOException {
		pf = new PropertyFileUtility();
		String url = pf.getProperty("url","C:\\Users\\lenovo\\Desktop\\New folder\\Selenium_M1\\Property File\\data.properties");
		String username = pf.getProperty("username", "C:\\Users\\lenovo\\Desktop\\New folder\\Selenium_M1\\Property File\\data.properties");
		String password = pf.getProperty("password", "C:\\Users\\lenovo\\Desktop\\New folder\\Selenium_M1\\Property File\\data.properties");	
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);
		lp = new OrangeLoginPOM(driver);
		lp.getUser().sendKeys(username);
		lp.getPwd().sendKeys(password);
		lp.getLgnBtn().click();

	}

}
