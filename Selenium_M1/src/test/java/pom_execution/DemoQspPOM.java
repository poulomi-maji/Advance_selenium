package pom_execution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DemoQspPOM {
	
	//declaration
	@FindBy(id = "name")
	private WebElement nameTF;
	
	@FindBy(id = "email")
	private WebElement emailTF;
	
	@FindBy(id = "password")
	private WebElement pwdTF;
	
	@FindBy(xpath = "//button[.='Register']")
	private WebElement registerBtn;	
	
	//initialization
	public DemoQspPOM(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	//utilization

	public void getNameTF() {
		nameTF.sendKeys("Admin");
	}

	public void getEmailTF() {
		 emailTF.sendKeys("admin@123");
	}

	public WebElement getPwdTF() {
		return pwdTF;
	}

	public WebElement getRegisterBtn() {
		return registerBtn;
	}
	
	

}
