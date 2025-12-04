package Main;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class CommonMethods {
	static WebDriver dr;
public static WebDriver Driver(String url) {
	dr=new EdgeDriver();
	dr.get(url);
	dr.manage().window().maximize();
	return dr;
}

public static String Excel(int i,int j) throws IOException {
	String filename="Details.xlsx";
	String sheetname="sheet1";
	 FileInputStream fis=new FileInputStream(filename);
	  XSSFWorkbook wb=new XSSFWorkbook(fis);
	  XSSFSheet sh=wb.getSheet(sheetname);
	  XSSFRow r=sh.getRow(i);
	  XSSFCell cell=r.getCell(j);
	  String s=cell.getStringCellValue();
	  return s;
}
}
