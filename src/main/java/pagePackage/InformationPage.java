package pagePackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InformationPage {

	WebDriver driver;
	
	@FindBy(name="firstName") WebElement firstname;
	@FindBy(name="lastName") WebElement lastname;
	@FindBy(name="postalCode") WebElement postalcode;
	@FindBy(name="continue") WebElement continuebtn;
	
	
	public InformationPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public void enterFirstname(String fname) {
		firstname.sendKeys(fname);
	}
	
	public void enterLastname(String lname) {
		lastname.sendKeys(lname);
	}
	
	public void enterPostalcode(String pcode) {
		postalcode.sendKeys(pcode);
	}
	
	public void clickContinue() {
		continuebtn.click();
	}
}
