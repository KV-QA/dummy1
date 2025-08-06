 package SeleniumConcept;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

 

public class FBBrowserLanch {

	public static void main(String[] args) throws InterruptedException, IOException {
		
		System.setProperty("Webdriver.chrome.driver", "C:\\Users\\USER\\eclipse-workspace\\AutomationProject\\Driver\\chromedriver.exe");
		

       WebDriver driver = new ChromeDriver();
driver.get("https://www.facebook.com/");

driver.manage().window().maximize();





WebElement username=driver.findElement(By.xpath("//*[@class='_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']"));
username.sendKeys("keerthi");

WebElement password=driver.findElement(By.xpath("//*[@class='_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']"));
password.sendKeys("keerthi");

WebElement loginButton=driver.findElement(By.xpath("//*[@class='_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']"));
loginButton.click();

WebElement logout=driver.findElement(By.xpath("//*[@class='_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']"));
logout.click();

username.sendKeys("keerthi");

password.sendKeys("keerthi");

loginButton.click();





JavascriptExecutor Execute = (JavascriptExecutor) driver;
//WITHOUT USING SENDKEYS WE CAN SEND VALUES USING JAVASCRIPT

//WebElement username=driver.findElement(By.xpath("//*[@class='inputtext _58mg _5dba _2ph-']"));
Execute.executeScript("arguments[0].setAttribute('value','keerthi')",username);




driver.findElement(By.xpath("(//*[@class='inputtext _58mg _5dba _2ph-'])[2]")).sendKeys("VASAN");
//driver.findElement(By.xpath("//*[@class='_9407 _5dba _9hk6 _8esg'][1]")).click();


WebElement hk = driver.findElement(By.xpath("//*[@class='_9407 _5dba _9hk6 _8esg'][1]"));
Select drop = new Select(hk); 
drop.selectByIndex(6);

WebElement kv = driver.findElement(By.xpath("//*[@class='_9407 _5dba _9hk6 _8esg'][2]"));
Select k = new Select(kv); 
k.selectByVisibleText("Nov");

WebElement KT = driver.findElement(By.xpath("//*[@class='_9407 _5dba _9hk6 _8esg'][3]"));
Select K = new Select(KT); 
K.selectByValue("2001");


Thread.sleep(3000);

//WITHOUT USING CLICK SYNTAX WE CAN CLICK VALUES USING JAVASCRIPT
WebElement clk=driver.findElement(By.xpath("(//*[@class='_8esa'])[2]"));
Execute.executeScript("arguments[0].click()",clk);

driver.findElement(By.xpath("(//*[@class='inputtext _58mg _5dba _2ph-'])[5]")).sendKeys("7904502844");
Thread.sleep(3000);

	
//driver.getTitle();
	System.out.println(driver.getTitle());
	
	//driver.getPageSource();
	System.out.println(driver.getPageSource());
	
	driver.navigate().to("https://www.amazon.in/");
	
	
	
	TakesScreenshot ts = (TakesScreenshot)driver;
	
	File source= ts.getScreenshotAs(OutputType.FILE);
	
	File path=new File("C:\\Users\\USER\\Downloads\\selenium ss.png");
	
	FileUtils.copyFile(source,path);

	//HOW CAN WE SELECT DROPDOWN VALUES WITHOUT USING SELECT CLASS
	
	/*
	 * System.out.println(text.getText());
	 * 
	 * text.click();
	 * 
	 * List<WebElement>
	 * lsElement=driver.findElements(By.xpath("//*[@name='birthday_month']/option"))
	 * ;
	 * 
	 * for(int i=0;i<lsElement.size();i++) {
	 * 
	 * if(lsElement.get(i).getText().equals("Nov")) {
	 * 
	 * lsElement.get(i).click();
	 * 
	 * }
	 */
		 
	//driver.close();
	//driver.quit();
	}

}
