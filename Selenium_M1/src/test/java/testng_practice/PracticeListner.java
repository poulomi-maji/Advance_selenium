package testng_practice;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(testng_practice.TestNgListner.class)
public class PracticeListner {
	
	@Test
	public void testCase1() {
		System.out.println("==Verify the name==");
	}
	@Test
	public void testCase2() {
		System.out.println("==Verify the Password==");
	}
	@Test
	public void testCase3() {
		System.out.println("==Verify the email==");
	}

}
