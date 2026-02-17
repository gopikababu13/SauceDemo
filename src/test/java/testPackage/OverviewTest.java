package testPackage;

import org.testng.annotations.Test;

import basePackage.BaseClass;
import pagePackage.CheckoutPage;
import pagePackage.InformationPage;
import pagePackage.LoginPage;
import pagePackage.OverviewPage;
import pagePackage.ProductPage;
import util.ExcelUtils;

public class OverviewTest extends BaseClass{
	
	@Test
	public void verifyInformation() throws InterruptedException {
		
		test=extent.createTest("Overview Verification");
		
		LoginPage lp=new LoginPage(driver);
		ProductPage pp=new ProductPage(driver);
		CheckoutPage cp=new CheckoutPage(driver);
		InformationPage ip=new InformationPage(driver);
		OverviewPage op=new OverviewPage(driver);
		
		
		String xl= "C:\\Users\\babug\\eclipse-workspace\\eclipse\\Saucedemo\\src\\test\\resources\\SaucedemoData\\SauceDemo.xlsx";
		String Sheet ="Sheet1";
		

			String customer_email=ExcelUtils.getCellValue(xl, Sheet, 4, 0);
			String customer_password=ExcelUtils.getCellValue(xl, Sheet, 4, 1);
			
			lp.enterUsername(customer_email);
			lp.enterPassword(customer_password);
			lp.clickLogin();
			

			Thread.sleep(2000);
			
			pp.clickCart();
			
			cp.clickCart();
			cp.clickCheckout();
			
			ip.enterFirstname("Gopika");
			ip.enterLastname("Babu");
			ip.enterPostalcode("6423427");
			ip.clickContinue();
			
			op.clickFinish();
			op.clickMenu();
			op.clickLogout();
	}
	

}
