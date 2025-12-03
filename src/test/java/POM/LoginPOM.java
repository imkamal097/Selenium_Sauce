package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPOM {
	
	public LoginPOM(WebDriver dr) {
		this.dr=dr;
		PageFactory.initElements(dr,this);
	}
	
   static WebDriver dr;
   @FindBy(id="user-name")
   WebElement uname;
   
   @FindBy(id="password")
   WebElement pwd;
   
   @FindBy(id="login-button")
   WebElement button;
   
   String xpath = "//span[@class='title']";
  
   public void entername(String name) {
	   uname.sendKeys(name);
   }
   public void enterpwd(String password) {
	   pwd.sendKeys(password);
   }
   public void loginbtn() {
	   button.click();
   }
   public boolean loginpass() {                   //check for correct login
	   return dr.findElement(By.xpath("//span[@class='title']")).isDisplayed();
   }

   
   
   
   
}
