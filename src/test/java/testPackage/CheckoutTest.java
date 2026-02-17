package testPackage;

import org.testng.annotations.Test;

import basePackage.BaseClass;
import pagePackage.CheckoutPage;
import pagePackage.LoginPage;
import pagePackage.ProductPage;
import util.ExcelUtils;


public class CheckoutTest extends BaseClass{
	
	@Test
	public void verifyCheckout() throws InterruptedException {
		
		test=extent.createTest("Checkout Verification");
		LoginPage lp=new LoginPage(driver);
		ProductPage pp=new ProductPage(driver);
		CheckoutPage cp=new CheckoutPage(driver);
		
		String xl= "C:\\Users\\babug\\eclipse-workspace\\eclipse\\Saucedemo\\src\\test\\resources\\SaucedemoData\\SauceDemo.xlsx";
		String Sheet ="Sheet1";
		
		//int rowCount=ExcelUtils.getRowCount(xl, Sheet);
			
			String customer_email=ExcelUtils.getCellValue(xl, Sheet, 4, 0);
			String customer_password=ExcelUtils.getCellValue(xl, Sheet, 4, 1);
			
			lp.enterUsername(customer_email);
			lp.enterPassword(customer_password);
			lp.clickLogin();

			Thread.sleep(2000);
			
			pp.clickCart();
			cp.clickCart();
			cp.clickCheckout();
	}
	

}
