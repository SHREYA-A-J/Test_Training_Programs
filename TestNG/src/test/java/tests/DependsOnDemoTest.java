package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import app.Calculator;

public class DependsOnDemoTest {
	Calculator cal = new Calculator();
	@Test
	public void openApplication() {
		System.out.println("Application opened successfully");
		Assert.assertTrue(true);
	}
	
    @Test(dependsOnMethods = "openApplication")
    public void loginTest() {
    	System.out.println("Login successful");
    	Assert.assertTrue(true);
    }
    
    @Test(dependsOnMethods = "loginTest")
    
    public void addTest() {
    	int result = cal.add(10,20);
    	System.out.println("Addition result is: " + result);
    	Assert.assertEquals(result, 30);
    }
}
