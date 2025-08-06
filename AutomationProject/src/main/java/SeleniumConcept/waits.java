package SeleniumConcept;

import java.io.IOException;
import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class waits {
	private static final FileUtils Fileutlise = null;

	public static void main (String[]args) throws InterruptedException, IOException {
		System.setProperty("Webdriver.chrome.driver","C:\\Users\\USER\\eclipse-workspace\\AutomationProject\\Driver\\chromedriver.exe" );
		
			
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
	//wait or sync
	//implicit wait//default  pulling time
	
	driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
	
 //driver.findElement(By.xpath("//*[@class='Pke_EE']")).sendKeys("apple 16");
	
 
 
        //explicit//default  pulling time
  WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
  
  WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='Pke_EE']")));
  element.sendKeys("apple 17");
	
  
  
	//fluent// pulling time
	
 Wait<WebDriver> wait1 = new FluentWait<WebDriver>(driver)
     .withTimeout(Duration.ofSeconds(10))
     .pollingEvery(Duration.ofSeconds(2))
     .ignoring(NoSuchElementException.class);

 WebElement elementt = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='_2iLD__']")));
 

 elementt.click();
 
	Thread.sleep(5000);
	driver.quit();
}
}