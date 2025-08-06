package SeleniumConcept;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class YouTubeHeadlessTest {
    public static void main(String[] args) throws InterruptedException {
      
        System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\USER\\\\eclipse-workspace\\\\AutomationProject\\\\Driver\\\\chromedriver.exe");

      
        ChromeOptions options = new ChromeOptions();
       // options.addArguments("--headless"); // Run in headless mode
       
        options.addArguments("--incognito");
       //  options.addArguments("--window-size=1920,1080"); // Set window size
       //  options.addArguments("--window-size=3440,1440");
        // Initialize WebDriver with ChromeOptions
        WebDriver driver = new ChromeDriver(options);
       Thread.sleep(3000);  
        // Open YouTube
        driver.get("https://www.youtube.com");

        // Print page title to verify
        System.out.println("Page Title: " + driver.getTitle());

        // Close the browser
       
    }
}