package instantVARIABLE;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class hk {
	
	public static void main(String[] args) {
		
		System.setProperty("Webdriver.chrome.driver", "C:\\Users\\USER\\eclipse-workspace\\AutomationProject\\Driver\\chromedriver.exe");
	
	    WebDriver driver =  new ChromeDriver();
	
	    driver.get("https://www.youtube.com/");
	
	
	}
}
