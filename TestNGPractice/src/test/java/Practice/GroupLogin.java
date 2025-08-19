package Practice;

import org.testng.annotations.Test;

public class GroupLogin {

	@Test(priority=1,groups = {"sanity"})
	void EmailLogin() {
		System.out.println("This is login by email");
	}
	
	@Test(priority=2,groups = {"sanity"})
	void FbLogin() {
		System.out.println("This is login by Fb");
	}
	
	@Test(priority=3,groups = {"sanity"})
	void InstaLogin() {
		System.out.println("This is login by Insta");
	}
}
