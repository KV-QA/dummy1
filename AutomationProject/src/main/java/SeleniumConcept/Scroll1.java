package SeleniumConcept;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scroll1 {
public static void main (String[]args) throws InterruptedException, IOException {
		
		System.setProperty("Webdriver.Chrome.driver", "C:\\Users\\USER\\eclipse-workspace\\AutomationProject\\Driver\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.youtube.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//*[@class='ytSearchboxComponentInput yt-searchbox-input title']")).sendKeys("dads life");
		driver.findElement(By.xpath("//*[@class='ytSearchboxComponentSearchButton']")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//*[@class='yt-icon-shape style-scope yt-icon yt-spec-icon-shape'])[5]")).click();
		driver.findElement(By.xpath("//*[text()='Contact us']")).click();
		
		JavascriptExecutor Execute = (JavascriptExecutor) driver;
		WebElement k=driver.findElement(By.xpath("//*[text()='webforms']"));
		Execute.executeScript("arguments[0].scrollIntoView(true)",k);
		
		Thread.sleep(6000);
		
		k.click();
		Thread.sleep(3000);
		
		WebElement t=driver.findElement(By.xpath("(//*[@class='as-button'])[1]"));
		Execute.executeScript("arguments[0].scrollIntoView(true)", t);
		Thread.sleep(3000);
		
		t.click();
		
		Thread.sleep(3000);
		WebElement h=driver.findElement(By.xpath("//*[text()='Thanks for your feedback!']"));
		Execute.executeScript("arguments[0].style.backgroundColor='yellow'",h);
		
		
		
//driver.quit();
}
}

