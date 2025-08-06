package testng;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class priority {
	@Test(priority=3)
	public void sample1() {
		System.out.println("3");
	}
@Test(priority=2)
	public void sample2() {
		System.out.println("2");
	}
	@Test(priority=7)
	public void sample3() {
		System.out.println("7");
	}
	@Test(priority=6)
	public void sample4() {
		System.out.println("6");
	}
	
	@Test(priority=-1)
	public void sample5() {
		System.out.println("-1");
	}
  
}
