package testPackage;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import basePackage.BaseClass;
import pagePackage.LoginPage;
import pagePackage.ProductPage;
import util.ExcelUtils;

public class BrokenLink extends BaseClass{
	
	

	@Test
	public void VerifyBrokenLink() throws InterruptedException {
		
		test=extent.createTest("BrokenLink Verification");
		
		LoginPage lp=new LoginPage(driver);
		
		
		String xl= "C:\\Users\\babug\\eclipse-workspace\\eclipse\\Saucedemo\\src\\test\\resources\\SaucedemoData\\SauceDemo.xlsx";
		String Sheet ="Sheet1";
		
			
		String customer_email=ExcelUtils.getCellValue(xl, Sheet, 4, 0);
		String customer_password=ExcelUtils.getCellValue(xl, Sheet, 4, 1);
			
		lp.enterUsername(customer_email);
		lp.enterPassword(customer_password);
		lp.clickLogin();
				
			
		Thread.sleep(2000);
			
		List<WebElement> links=driver.findElements(By.tagName("a"));
		for(int i=0;i<links.size();i++) {
			String hrefval=links.get(i).getDomAttribute("href");
			System.out.println();
			System.out.println(hrefval);
			VerifyBrokenLink(hrefval);
		}
		
	}

	private void VerifyBrokenLink(String hrefval) {
		try {
			URI url=new URI(hrefval);
			HttpURLConnection con=(HttpURLConnection) url.toURL().openConnection();
			int responsecode=con.getResponseCode();
			if(responsecode==200) {
				System.out.println("Success : "+hrefval);
			}else {
				System.out.println("Broken : "+hrefval);
			}
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
	}
}
