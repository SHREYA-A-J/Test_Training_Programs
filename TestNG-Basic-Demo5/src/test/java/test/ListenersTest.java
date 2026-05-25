package test;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(MyTestListener.class)
public class ListenersTest {

	@Test
	public void loginTest() {
		System.out.println("Login test is running");
		Assert.assertTrue(true);
	}
	
	@Test
	public void paymentTest() {
		System.out.println("Payment test is running");
		Assert.assertEquals(1000, 100);
	}
	
	@Test
	public void failedTest() {
		System.out.println("Failed test is running");
		Assert.assertEquals(30, 20);
	}
}
