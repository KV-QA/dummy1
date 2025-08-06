 package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class POM {
   
    public POM(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath="//*[@class='inputtext _55r1 _6luy']")
    public WebElement Username;

    @FindBy(xpath="//*[@class='_6luy _55r1 _1kbt']")
    public WebElement Password;

   
   
    
}       