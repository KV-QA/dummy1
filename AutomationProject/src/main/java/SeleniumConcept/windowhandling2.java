package SeleniumConcept;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowhandling2 {public static void main (String[]args) throws InterruptedException, IOException {
	
	System.setProperty("Webdriver.Chrome.driver", "C:\\Users\\USER\\eclipse-workspace\\AutomationProject\\Driver\\chromedriver.exe");
	WebDriver driver= new ChromeDriver();
	driver.get("https://www.flipkart.com/");
	driver.manage().window().maximize();
	
    driver.findElement(By.xpath("//*[@class='Pke_EE']")).sendKeys("iphone16");
	driver.findElement(By.xpath("//*[@class='_2iLD__']")).click();

    driver.getCurrentUrl();
    System.out.println(driver.getCurrentUrl());
   
     String parentwindow = driver.getWindowHandle();
	 System.out.println(parentwindow);
    
   
   
    
    Thread.sleep(3000);
    
    driver.findElement(By.xpath("(//*[@class='KzDlHZ'])[2]")).click();
    
    Thread.sleep(3000);
    Set<String> windows=driver.getWindowHandles();
    System.out.println(windows);
    
    List<String> to=new ArrayList<String>(windows);    
    Thread.sleep(3000);
    driver.switchTo().window(to.get(1));

    Thread.sleep(3000);
    driver.getCurrentUrl();
    System.out.print(driver.getCurrentUrl());
    Thread.sleep(3000);
   driver.findElement(By.xpath("//*[@class='QqFHMw vslbG+ _3Yl67G _7Pd1Fp']")).click();
    
    
    
Thread.sleep(5000);
  //driver.quit();
}
}
