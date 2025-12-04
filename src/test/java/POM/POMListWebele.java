package POM;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POMListWebele {

	static WebDriver dr;

	public POMListWebele(WebDriver dr) {
		//super();
		this.dr = dr;
		PageFactory.initElements(dr,this);
	}
	@FindBy(tagName = "a")
	static List<WebElement> list1;
	
	public static List<WebElement> list(){
		return list1; 
	}

	
  
	
	
}
