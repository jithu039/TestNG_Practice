package Practice;

import org.testng.annotations.Test;

public class GroupSignUp {
	
	@Test(priority=1,groups = {"regression"})
	void SignUpEmail() {
		System.out.println("This is signup by email");
	}
	
	@Test(priority=2,groups = {"regression"})
	void SignUpFb() {
		System.out.println("This is signup by Fb");
	}
	
	@Test(priority=3,groups = {"regression"})
	void SignUpInsta() {
		System.out.println("This is signup by Insta");
	}

}
