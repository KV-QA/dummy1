package PageObjectModel;

import org.openqa.selenium.WebDriver;

public class PageObjectManager {
WebDriver driver;
 FACEBOOK FB;
 FLIPKAR FK;
 POM pom;
 
 public PageObjectManager(WebDriver driver) {
	 this.driver=driver;
	 
 }
 public FACEBOOK getFACEBOOKElement() {
	 if (FB==null) {
		 FB= new FACEBOOK(driver);
	 }
	 return FB;
 }
 public FLIPKAR getFLIPKARElement() {
	 if(FK==null) {
		 FK= new FLIPKAR(driver);
	 }
	 return FK;
 }
 
}

 
