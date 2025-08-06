package SeleniumConcept;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowshandling {
	

	public static void main (String[]args) throws InterruptedException, IOException {
		
		System.setProperty("Webdriver.Chrome.driver", "C:\\Users\\USER\\eclipse-workspace\\AutomationProject\\Driver\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Windows.html");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//*[text()='    click   ']")).click();
		
		driver.getCurrentUrl();
		System.out.println(driver.getCurrentUrl());
		
		
		
		Set<String> windows= driver.getWindowHandles();
		System.out.println(windows);
		
		List<String> list=new ArrayList<String>(windows);
		driver.switchTo().window(list.get(1));
		
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
	//to close previous tab
		
		driver.switchTo().window(list.get(0));
		driver.close();
		
		Thread.sleep(10000);
		driver.quit();
		
	}}