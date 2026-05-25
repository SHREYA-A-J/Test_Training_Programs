package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import app.Calculator;

public class CalculatorDivideTest {
	@Test
	public void login() {
		System.out.println("Login successful");
		
}
	@Test
	public void testDivide2() {
		Calculator cal = new Calculator();
		int result = cal.Divide(10,10);
		Assert.assertEquals(result, 1,"This is ading number");
	}

}
