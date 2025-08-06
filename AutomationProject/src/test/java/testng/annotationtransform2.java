package testng;

import org.testng.annotations.Test;

public class annotationtransform2 {
	@Test
	public void sample1() {
		System.out.println("3");
	}
@Test
	public void sample2() {
		System.out.println("fail1");
		System.out.println(0/0);
 
	}
	@Test
	public void sample3() {
		System.out.println("7");
	}
	@Test
	public void sample4() {
		System.out.println("6");
	}
	
	@Test
	public void sample5() {
		System.out.println("fail2");

		System.out.println(6/0);
	}
  
}


