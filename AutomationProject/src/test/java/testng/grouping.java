package testng;

import org.testng.annotations.Test;

public class grouping {
	
	
	@Test(groups = {"hari"})
	public void test1() {
	    System.out.println(" 1");
	}
	
	@Test(groups = {"hari"})
	public void tests() {
	    System.out.println("2");
	}

	@Test(groups = {"hari", "keerthi"})
	public void test2() {
	    System.out.println("3");
	}

	@Test(groups = {"keerthi"})
	public void test3() {
	    System.out.println("4");
	}

	@Test(groups = {"arul"})
	public void test4() {
	    System.out.println("5");
	} 
}
