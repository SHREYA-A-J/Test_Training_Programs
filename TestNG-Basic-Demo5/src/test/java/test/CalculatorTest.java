package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import app.Calculator;

public class CalculatorTest {
@Test
public void testAdd1() {
	Calculator cal = new Calculator();
	int result = cal.add(10,30);
	Assert.assertEquals(result, 40,"This is ading number");
}

@Test(priority=0)
public void testAdd2() {
	Calculator cal = new Calculator();
	int result = cal.add(15,30);
	Assert.assertEquals(result, 45,"This is ading number");
}

@Test
public void login() {
	System.out.println("Login succesfull");
}

@Test(priority=0)
public void testSubtarct() {
	Calculator cal = new Calculator();
	int result = cal.add(30,15);
	Assert.assertEquals(result, 15,"This is subtracting number");
}

@Test(priority=1)
public void testSubtarct1() {
	Calculator cal = new Calculator();
	int result = cal.add(30,10);
	Assert.assertEquals(result, 20,"This is subtracting number");

}
}