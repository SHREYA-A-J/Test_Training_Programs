package test;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertionTest {
	
	@Test
	public void sodtAssertionDemo() {
		System.out.println("Step 1:Start soft assertion demo");
		SoftAssert soft = new SoftAssert();
		
		soft.assertEquals(2+2,4,"Math failed!");
		System.out.println("Step 2 : Still running...");
		
		soft.assertTrue("Selenium".contains("Java"),"Soft Assert Failed: Selenium does not contain Java");
		System.out.println("Step 3 : Still running even after failure");
		
		soft.assertEquals("TestNG", "Testing", "Soft Assert Failed: Case mismatch");
		System.out.println("Step 4 : Still running... collected all failures");
		
		soft.assertAll();
			
		
	}

}
