package SeleniumConcept;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class practise1 {
public static void main (String[]args) throws InterruptedException, AWTException {
	System.setProperty("Webdriver.chrome.driver", "C:\\Users\\USER\\eclipse-workspace\\AutomationProject\\Driver\\chromedriver.exe");
	
	WebDriver driver= new ChromeDriver();
	driver.get("https://www.youtube.com/");
	driver.manage().window().maximize();
	Thread.sleep(3000);
	
	driver.findElement(By.xpath("//*[@class='ytSearchboxComponentInput yt-searchbox-input title']")).sendKeys("hanumankind songs");
	Thread.sleep(3000);
	
	Robot robo = new Robot();
	robo.keyPress(KeyEvent.VK_ENTER);
	robo.keyRelease(KeyEvent.VK_ENTER);
	Thread.sleep(4000);
	
	driver.navigate().to("https://www.flipkart.com/");
	
	Thread.sleep(3000);
	
	JavascriptExecutor execute =  (JavascriptExecutor) driver ;
	
	Actions action = new Actions (driver);
	WebElement move = driver.findElement(By.xpath("//*[text()='Home & Furniture']"));
	action.moveToElement(move).perform();
	
driver.findElement(By.xpath("//*[text()='Table Linen Sets']")).click();
	
	
	Thread.sleep(3000);
	WebElement one = driver.findElement(By.xpath("//*[text()='Contact Us']"));
	execute.executeScript("aruguments[0].scrollIntoView(true)", one);
	Thread.sleep(3000);
	
    execute.executeScript("arguments[0].Click()", one);
    
   Thread.sleep(3000);
//    
//	
//    
//   
  driver.quit();
//	
}
}