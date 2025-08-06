package SeleniumConcept;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class popup {
	

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\USER\\eclipse-workspace\\AutomationProject\\Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();   // browser launch 
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();   // maximizing  browser
		driver.get("https://demoqa.com/alerts");
		JavascriptExecutor execute=(JavascriptExecutor)driver;
		
		WebElement aa = driver.findElement(By.xpath("(//*[text()='Widgets'])"));
	    execute.executeScript("arguments[0].scrollIntoView(false)", aa);
	    Thread.sleep(3000);
		
		
		Alert alert = driver.switchTo().alert();
	  
	    //SIMPLE ALERT
	    driver.findElement(By.xpath("(//*[text()='Click me'])[1]")).click();
		Thread.sleep(3000);
		alert.accept();
		
		// CONFORM ALERT
	    driver.findElement(By.xpath("(//*[text()='Click me'])[3]")).click();
	    Thread.sleep(3000);
	    alert.dismiss();
	    
	    //PROMT ALERT   
	    driver.findElement(By.xpath("(//*[text()='Click me'])[4]")).click();
	    Thread.sleep(3000);
	    alert.sendKeys("keerthi");
	    alert.accept();
	    
 
	    
		
		
		
		
		Thread.sleep(6000);
	
//	driver.quit();
	
	}
}