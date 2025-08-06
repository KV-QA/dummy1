package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FACEBOOK {
	 public FACEBOOK (WebDriver driver) {
	        PageFactory.initElements(driver, this);
	    }
	 
	 @FindBy(xpath="//*[@class='inputtext _58mg _5dba _2ph-']")
	 public WebElement fname ;
	 
	 @FindBy(xpath="(//*[@class='inputtext _58mg _5dba _2ph-'])[2]")
	 public WebElement lname ;

}
