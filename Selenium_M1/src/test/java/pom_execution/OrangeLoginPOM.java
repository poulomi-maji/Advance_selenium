package pom_execution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrangeLoginPOM {
	
	@FindBy(name = "username")
	private WebElement user;
	
	@FindBy(name = "password")
	private WebElement pwd;
	
	@FindBy(xpath = "//button[.=' Login ']")
	private WebElement lgnBtn;
	
	public OrangeLoginPOM(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getUser() {
		 return user;
	}

	public WebElement getPwd() {
		 return pwd;
	}

	public WebElement getLgnBtn() {
		return lgnBtn;
	}
	
	

}
