package SeleniumConcept;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scroll {
public static void main (String[]args) throws InterruptedException, IOException {
		
		System.setProperty("Webdriver.Chrome.driver", "C:\\Users\\USER\\eclipse-workspace\\AutomationProject\\Driver\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.youtube.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//*[@class='ytSearchboxComponentInput yt-searchbox-input title']")).sendKeys("vj sidhu vlogs");
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//*[@class='ytSuggestionComponentSuggestion ytSuggestionComponentSuggestionHover'])[1]")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("(//*[@class='yt-core-image yt-core-image--fill-parent-height yt-core-image--fill-parent-width yt-core-image--content-mode-scale-aspect-fill yt-core-image--loaded'])[1]")).click();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("(//*[@class='yt-icon-shape style-scope yt-icon yt-spec-icon-shape'])[5]")).click();
		Thread.sleep(3000);
		
		 WebElement gh= driver.findElement(By.xpath("//*[text()='Policy & Safety']"));
		 gh.click();
		 
		 Thread.sleep(3000);
		 WebElement vh= driver.findElement(By.xpath("//*[text()='Monetization Policies']"));
		 
		JavascriptExecutor k = (JavascriptExecutor)driver;
		
//		k.executeScript("window.scrollBy(0,500)");
//		Thread.sleep(3000);
//		k.executeScript("window.scrollBy(0,-500)");
//		Thread.sleep(3000);
		
		k.executeScript("arguments[0].scrollIntoView(true)",vh);
		Thread.sleep(3000);
		
	WebElement kk = driver.findElement(By.xpath("//*[text()='broader suite of policies']"));
		Thread.sleep(3000);

		k.executeScript("arguments[0].scrollIntoView(false)",kk);
	Thread.sleep(3000);
		
		driver.quit();
	} 
}
