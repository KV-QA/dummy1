package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FLIPKAR {
	 public FLIPKAR (WebDriver driver) {
	        PageFactory.initElements(driver, this);
	    }
	 
	 @FindBy(xpath="//*[@class='_3RX0a-']")
	 public WebElement cart ;
	 
	 
	 @FindBy(xpath="//*[text()='TVs & Appliances']")
	 public WebElement click;


	public void click() {
		// TODO Auto-generated method stub
		
	}
	 
}
