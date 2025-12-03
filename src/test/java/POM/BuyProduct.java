package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BuyProduct {
     static WebDriver dr;
	public BuyProduct(WebDriver dr) {
		super();
		this.dr=dr;
		PageFactory.initElements(dr,this);
	}

	@FindBy(className = "product_sort_container")
	WebElement sortby;
	@FindBy(xpath = "//select[@class='product_sort_container']/option[2]")
	WebElement sorted;
	@FindBy(xpath = "//button[@name='add-to-cart-test.allthethings()-t-shirt-(red)']")
	WebElement addtocart;
	
	public void dropdown() {
		sortby.click();
	}
	
	public void dropselect() {
		sorted.click();
	}
	 
	public void ad2cart() {
		addtocart.click();
	}
	public int checkaddtocart() {
		String str = dr.findElement(By.xpath("//a[@class='shopping_cart_link']/span")).getText();
		return Integer.parseInt(str);
	}
	
}
