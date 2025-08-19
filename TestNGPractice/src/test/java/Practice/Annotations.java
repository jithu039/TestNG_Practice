package Practice;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotations {
	
	@BeforeSuite
	void bs() {
		System.out.println("This is before suite");
	}
	
	@AfterSuite
	void as() {
		System.out.println("This is after suite");
	}
	
	@BeforeTest
	void bt() {
		System.out.println("This is before test");
	}
	
	@AfterTest
	void at() {
		System.out.println("This is after test");
	}
	
	@BeforeMethod
	void bf() {
		System.out.println("This is before method");
	}
	
	@AfterMethod
	void af() {
		System.out.println("This is after method");
	}
	
	
	@Test(priority=2)
	void basket() {
		System.out.println("user at chekout page");
	}
	
	@Test(priority=1)
	void search() {
		System.out.println("user search for products");
	}
	
	@Test
	void checkout() {
		System.out.println("user adding products to basket");
	}

	@Test(priority=3)
	void placeorder() {
		System.out.println("user placed the order");
	}

}
