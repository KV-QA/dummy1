package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginTest {
    public static void main(String[] args) throws InterruptedException {
        //System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
    	
        WebDriverManager.chromedriver().setup();
        
        WebDriver driver = new ChromeDriver();

       
      //  driver.get("https://www.facebook.com/");

        POM obj = new POM(driver);
        
        
          
      // obj.Username.sendKeys("harishKumar");
        
       PageObjectManager obk = new PageObjectManager(driver);
       
       driver.get("https://www.flipkart.com/");
       Thread.sleep(3000);
       obk.FK.cart.click();       
    }
}