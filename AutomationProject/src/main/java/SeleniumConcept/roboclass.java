package SeleniumConcept;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class roboclass {


	public static void main(String[] args) throws InterruptedException, AWTException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\USER\\eclipse-workspace\\AutomationProject\\Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();  

		driver.manage().window().maximize();  
		driver.get("https://www.ilovepdf.com/pdf_to_word");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//*[text()='Select PDF file']")).click(); 
		Thread.sleep(3000);
		
		String path= "C:\\Users\\USER\\Downloads\\automation tester.pdf";
		
		
		StringSelection select = new StringSelection(path);
		
       Toolkit.getDefaultToolkit().getSystemClipboard().setContents(select, null);
       Robot robo = new Robot ();
       
       
       robo.keyPress(KeyEvent.VK_CONTROL);
      robo.keyPress(KeyEvent.VK_V);
      robo.delay(3000);
      
       robo.keyRelease(KeyEvent.VK_CONTROL);
       robo.keyRelease(KeyEvent.VK_V);
       robo.delay(3000);
       
       robo.keyPress(KeyEvent.VK_ENTER);
       robo.keyRelease(KeyEvent.VK_ENTER);
       
       robo.delay(3000);
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
		//driver.quit();
}}
