package testng;

import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import org.testng.annotations.Test;

public class ParameterTest {
	
	
	  @Test
	 
	  @Parameters ({"username", "Password" })
	  public void sample1(@Optional("guru")String name,String password) { 
	  System.out.println("the user name is"+name);
	  System.out.println("the password is "+password);
	  
	  }
	  
 //@Tests
	  
//	  @Parameters ({"username", "Password" })
//	  public void sample(@Optional("guru")String name,String password) { 
//	  System.out.println("the user name is"+name);
//	  System.out.println("the password is "+password);
//	  
//	  }
	  
	  
	 
	 
	}




    
     
