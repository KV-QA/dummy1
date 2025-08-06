package SeleniumConcept;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class frames {

	public static void main(String[] args) throws InterruptedException{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\USER\\eclipse-workspace\\AutomationProject\\Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();  

		driver.manage().window().maximize();  
		driver.get("https://letcode.in/frame");

		
		WebElement frame = driver.findElement(By.xpath("//iframe[@src='frameui']"));
	    driver.switchTo().frame(frame);
	  	Thread.sleep(3000);
		
	    driver.findElement(By.xpath("//*[@name='fname']")).sendKeys("Bottle");
		Thread.sleep(3000);
		
		
		WebElement frame1 = driver.findElement(By.xpath("//*[@src='innerframe']"));
	    driver.switchTo().frame(1);
	    Thread.sleep(3000);
	    
		driver.findElement(By.xpath("//*[@name='email']")).sendKeys("bottlekumar@gmail.com");
		driver.switchTo().parentFrame();
		
		driver.findElement(By.xpath("//*[@name='lname']")).sendKeys("kumar");
		Thread.sleep(4000);
		
		driver.switchTo().defaultContent();
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//*[@class='card-footer-item']")).click();
		Thread.sleep(3000);
		driver.quit();
	}}
