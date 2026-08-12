package testng_practice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Priority_keyword2 {
	
	@Test(priority = -1)
	public void register() {//invocation count, enabled = false , 
		Assert.fail();
		System.out.println("***registered****");
	}
	
	@Test(priority = 0, dependsOnMethods = "register")
	public void login() {
		System.out.println("***logged in****");
	}
	
	@Test(priority = 1, dependsOnMethods = "login")
	public void home() {
		System.out.println("***home****");
	}
	
	@Test(priority = 2)
	public void logout() {
		System.out.println("***logout****");
	}
	
	

}
