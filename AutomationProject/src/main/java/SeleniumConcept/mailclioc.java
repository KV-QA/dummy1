package SeleniumConcept;

import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class mailclioc {

		public static void main (String[]args) throws InterruptedException {
			
			System.setProperty("Webdriver.Chrome.driver", "C:\\Users\\USER\\eclipse-workspace\\AutomationProject\\Driver\\chromedriver.exe");
			WebDriver driver= new ChromeDriver();
			// driver.get("https://www.google.com/"); 
			driver.manage().window().maximize();
			
			//driver.findElement(By.xpath("//*[@class=\"gb_X\"]")).click();
			
			driver.findElement(By.xpath("//*[@class=\"gLFyf\"]")).click();
			
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//*[@class=\"gLFyf\"]")).sendKeys("selenium");
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("(//*[text()=\"selenium\"])[5]")).click();
		
		Thread.sleep(3000);

}}
