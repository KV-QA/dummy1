package testng;

import org.testng.annotations.Test;

public class IRetryanalyzerr {
	
@Test(retryAnalyzer=Iretryanalyzermain.class,timeOut=20000)
	public void sample() {
	System.out.println("fail");
	System.out.println(0/0);
	
	}

}
