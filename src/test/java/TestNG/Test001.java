package TestNG;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.fail;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Main.CommonMethods;
import POM.BuyProduct;
import POM.CheckoutPOM;
import POM.LoginPOM;

public class Test001 {
	static WebDriver dr;
	LoginPOM l;
	BuyProduct b;
	CheckoutPOM c;
	
	@BeforeClass
	public void launch() throws IOException {
		dr=CommonMethods.Driver("https://www.saucedemo.com/");
	l = new LoginPOM(dr);
	b = new BuyProduct(dr);
	c = new CheckoutPOM(dr);
		l.entername(CommonMethods.Excel(1, 0));
		l.enterpwd(CommonMethods.Excel(1, 1));
		l.loginbtn();
	}
	@Test
	public void Test1() {
		assertEquals(true,l.loginpass());
		b.dropdown();
		b.dropselect();
		b.ad2cart();
		assertEquals(1,b.checkaddtocart());
	}

	@Test
	public void Test2()
	{
		c.checkoutweb();
		c.checkoutbtn();
		c.firstname("Kamal");
		c.lastname("S");
		c.postalcode("4567321");
		c.continuebtn();
		c.finishbutton();
		assertEquals(c.success(),"Thank you for your order!");
	}
	
	@AfterClass
	public void close() {
		dr.quit();
	}

}
