package SeleniumConcept;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataproviderss {

@DataProvider(name= "TestIT")  
	   public Object testdata() {                                    
	   Object obj [][] = new Object [2][3];
	                                                                
	 obj[0][0] = "username";                                      
	 obj[0][1] = "password";                                      
	 obj[0][2] = "age";


	obj[1][0] = "username";
	obj[1][1] = "password";
	obj[1][2] = "age";

	   return obj;

	 }

@Test (dataProvider= "TestIT")
 public void  k(String a, String b ,String c) {
	
	System.out.print(c);
	
}
}
