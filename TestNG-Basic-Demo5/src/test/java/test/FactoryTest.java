package test;

import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

public class FactoryTest {
	private final String name;
	
	public FactoryTest(String name) {
		this.name= name;
	}
	
	@Test(priority=1,groups = {"smoke"})
	public void printNameSmoke() {
	System.out.println("Smoke test running for:"+name);
	Assert.assertNotNull(name, "Name should not be null");
	}
	
	@Test(groups = {"regression"})
	public void printNameRegression() {
		System.out.println("Regression test running for: "+name);
		Assert.assertTrue(name.length() > 0 ,"Name should not be empty ");
	}
	
	@Factory
	public static Object[] createObjects() {
		return new Object[] {
				new FactoryTest("Aravindh"),
				new FactoryTest("Dhanush"),
				new FactoryTest("Rohan")
		};
	}
}



	
