package TestNG;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Main.CommonMethods;
import POM.LoginPOM;
import POM.POMListWebele;

public class Test002 {
	static WebDriver dr;
	LoginPOM l;
	POMListWebele p;

	
@BeforeClass
public void before() throws IOException {
	dr=CommonMethods.Driver("https://www.saucedemo.com/");
	l = new LoginPOM(dr);
	p = new POMListWebele(dr);
	l.entername(CommonMethods.Excel(1, 0));
	l.enterpwd(CommonMethods.Excel(1, 1));
	l.loginbtn();
}
	@Test
	public void test1() { 
		
		List<WebElement> links = POMListWebele.list();
		//assertEquals(20, links.size());
		for (WebElement link : links) {
		    if (!link.isDisplayed()) 
		    	continue;
		    String text = link.getText();                  
		    String href = link.getAttribute("href"); 
		    
		    if (text != null && !text.isEmpty() && href != null && !href.isEmpty()) {
		        System.out.println(text + " <<===>> " + href);
		    }  
		}
	}
	@AfterClass
	public void close() {
		dr.quit();
	}

}
