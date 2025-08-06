package SeleniumConcept;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Youtube {
	private static final FileUtils FileUtlis = null;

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
		TakesScreenshot k =(TakesScreenshot) driver;
		File Source=k.getScreenshotAs(OutputType.FILE);
		File Path=new File("C:\\Users\\USER\\OneDrive\\Pictures\\pics.png");
		FileUtils.copyFile(Source,Path);
		
		Thread.sleep(3000);
		driver.quit();

	}
	

}
