package SeleniumConcept;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class frames2 {
	
	public static void main(String[] args) throws InterruptedException{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\USER\\eclipse-workspace\\AutomationProject\\Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();  

		driver.manage().window().maximize();  
		driver.get("https://demo.automationtesting.in/Frames.html");

		Thread.sleep(3000);
		
	   driver.findElement(By.xpath("(//*[@class='analystic'])[2]")).click();
	   
	   WebElement frame = driver.findElement(By.xpath("//*[text()='Nested iFrames']"));
		driver.switchTo().frame(frame);
		Thread.sleep(3000);
		
		
		  
		WebElement frame1 = driver.findElement(By.xpath("//iframe[@id='singleframe']"));
		driver.switchTo().frame(frame1);
		Thread.sleep(3000);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		Thread.sleep(4000);
		driver.quit();
	}
}
