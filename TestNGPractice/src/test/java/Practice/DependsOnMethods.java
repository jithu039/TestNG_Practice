package Practice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependsOnMethods {
	
	@Test(priority=1)
	void login() {
		Assert.assertTrue(true);
	}
	
	@Test(priority=2,dependsOnMethods= {"login"})
	void Add() {
		Assert.assertTrue(true);
	}
	
	@Test(priority=3,dependsOnMethods= {"login","Add"})
	void Checkout() {
		Assert.assertTrue(false);
	}
	
	@Test(priority=4,dependsOnMethods= {"Checkout"})
	void Placeorder() {
		Assert.assertTrue(true);
	}
	
	@Test(priority=5)
	void Review() {
		Assert.assertTrue(true);
	}


}
