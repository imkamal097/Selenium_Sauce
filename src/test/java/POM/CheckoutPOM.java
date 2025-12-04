package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPOM {
       static WebDriver dr;
  public CheckoutPOM(WebDriver dr) {
	  super();
		this.dr=dr;
		PageFactory.initElements(dr,this);
	}
@FindBy(xpath = "//a[@class='shopping_cart_link']/span")
  WebElement checkoutpage;
  
  @FindBy(xpath = "//button[@id='checkout']")
  WebElement checkout;
  
  @FindBy(id = "first-name")
  WebElement fname;
  
  @FindBy(id="last-name")
  WebElement lname;
  
  @FindBy(xpath= "//input[@id='postal-code']")
  WebElement pcode;
  
  @FindBy(id="continue")
  WebElement continuebtn;
  
	@FindBy(xpath = "//button[@id='finish']")
	WebElement finishbtn;
	
	
	
	public void checkoutweb() {
		checkoutpage.click();
	}
	
	public void checkoutbtn() {
		checkout.click();
	}
	public void firstname(String name1) {
		fname.sendKeys(name1);
	}
	public void lastname(String name2) {
		lname.sendKeys(name2);
	}
	public void postalcode(String post) {
		pcode.click();
		pcode.sendKeys(post);
	}
	public void continuebtn() {
		continuebtn.click();
	}
	public void finishbutton() {
		finishbtn.click();
	}
	public String success() {
		return dr.findElement(By.className("complete-header")).getText();
	}
}
