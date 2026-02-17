package testPackage;

import org.testng.annotations.Test;

import basePackage.BaseClass;
import pagePackage.LoginPage;
import util.ExcelUtils;

public class LoginTest extends BaseClass{
	@Test
	public void verifyLogin() {
		
		test=extent.createTest("Login Verification");
		LoginPage lp=new LoginPage(driver);
		
		
		
		String xl= "C:\\Users\\babug\\eclipse-workspace\\eclipse\\Saucedemo\\src\\test\\resources\\SaucedemoData\\SauceDemo.xlsx";
		String Sheet ="Sheet1";
		
		int rowCount=ExcelUtils.getRowCount(xl, Sheet);
		for(int i=1;i<=rowCount;i++) {
			
			String customer_email=ExcelUtils.getCellValue(xl, Sheet, i, 0);
			String customer_password=ExcelUtils.getCellValue(xl, Sheet, i, 1);
			
			lp.enterUsername(customer_email);
			lp.enterPassword(customer_password);
			lp.clickLogin();
			
			driver.navigate().refresh();
			
			
			
		}
		
		
	}

}


