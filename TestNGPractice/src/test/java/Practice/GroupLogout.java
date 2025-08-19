package Practice;

import org.testng.annotations.Test;

public class GroupLogout {
	
	@Test(priority=1,groups = {"sanity", "regression","smoke"})
	void EmailLogout() {
		System.out.println("This is logout by email");
	}
	
	@Test(priority=1,groups = {"sanity","smoke"})
	void FbLogout() {
		System.out.println("This is logout by Fb");
	}
	
	@Test(priority=1,groups = {"sanity","regression"})
	void InstaLogout() {
		System.out.println("This is logout by Insta");
	}

}
