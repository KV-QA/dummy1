package testng;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataprovider {

	@DataProvider(name = "loginData")
	
	
	
	public Object[][] getLoginData() {
	    return new Object[][] {
	        { "user1", "pass1" },
	        { "user2", "pass2" },
	        { "user3", "pass3" }
	    };
	}

	@Test(dataProvider = "loginData")
	public void loginTest(String username, String password) {
	    System.out.println("Username: " + username + ", Password: " + password);
	}
	@Test(dataProvider = "loginData")
	public void loginTejst(String usernamee, String ps) {
	    System.out.println("Username: " + usernamee + ", Password: " + ps);
	}
}
