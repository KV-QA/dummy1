
package SeleniumConcept;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Flipkart {
	private static final FileUtils Fileutlise = null;

	public static void main (String[]args) throws InterruptedException, IOException {
		System.setProperty("Webdriver.chrome.driver","C:\\Users\\USER\\eclipse-workspace\\AutomationProject\\Driver\\chromedriver.exe" );
		
			
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
		
		  //MOUSE OVER ACTION
		  
		  Actions action = new Actions(driver);
	
    WebElement mouseover = driver.findElement(By.xpath("//*[text()='Fashion']"));		
    action.moveToElement(mouseover).perform();
    Thread.sleep(3000);
     
    driver.findElement(By.xpath("(//*[@class='_3490ry'])[2]")).click();
	Thread.sleep(6000);
	
	WebElement mouseover1= driver.findElement(By.xpath("//*[text()='TVs & Appliances']"));
	action.moveToElement(mouseover1).perform();
	Thread.sleep(3000);
	
	driver.findElement(By.xpath("//*[text()='Vacuum Cleaners']")).click();
	Thread.sleep(3000);
	
	
	TakesScreenshot k = (TakesScreenshot) driver;
	File Source =k.getScreenshotAs(OutputType.FILE);
	File Path =new File("C:\\Users\\USER\\OneDrive\\Desktop\\keerthi.png");
	FileUtils.copyFile(Source,Path);
	Thread.sleep(3000);
	driver.quit();
	
	Thread.sleep(6000);
	
	driver.quit();

	
	}

}
