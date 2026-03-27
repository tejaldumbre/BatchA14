package Listeners;

import static org.testng.Assert.fail;

import org.testng.annotations.Test;

public class TestCaseWithScreenshot {
	
	@Test(priority = 0)
	
	public void main1() {
		System.out.println("Main 1");	
	}
	
@Test(priority = 1)
	
	public void main2() {
		System.out.println("Main 2");
		fail();
	}

	@Test(priority = 2, dependsOnMethods = "main2")

	public void main3() {
	System.out.println("Main 3");	
}

}
