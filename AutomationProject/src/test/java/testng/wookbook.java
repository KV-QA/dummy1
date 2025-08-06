package testng;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class wookbook {
 
	
	@BeforeSuite
	public void sample1() {
		System.out.println("beforesuit");
	}
	@AfterSuite
	public void sample2() {
		System.out.println("aftersuit");
	}
	@BeforeTest
	public void sample3() {
		System.out.println("beforetest");
	}
	@AfterTest
	public void sample4() {
		System.out.println("aftertest");
	}
	
    @BeforeClass
	public void sample5() {
		System.out.println("beforeclass");
	}
    @AfterClass
	public void sample6() {
		System.out.println("afterclass");
	}
    @BeforeMethod
	public void sample7() {
		System.out.println("beforemethod");
	}
    @AfterMethod
	public void sample8() {
		System.out.println("aftermethod");
	}
    
    @Test
	public void sample9() {
		System.out.println("test");
	}


	

	


	




}
