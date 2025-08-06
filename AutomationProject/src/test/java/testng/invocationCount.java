package testng;

import org.testng.annotations.Test;

public class invocationCount {
	// IT WILL RUN MULTIPLE TIME 
@Test(invocationCount=5)
	public void sample1() {
		System.out.println("beforesuit");
	}

// ENABLED  IS USED TO SKIP THE METHOD USEING FALSE KEYWORD

@Test(invocationCount=2,enabled=false)
	public void sample2() {
		System.out.println("aftersuit");
	}

@Test(invocationCount=2)
	public void sample3() {
		System.out.println("beforetest");
	 

}}
