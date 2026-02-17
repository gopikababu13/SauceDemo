package pagePackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OverviewPage {
	
WebDriver driver;
	
	@FindBy(name="finish") WebElement finishbtn;
	@FindBy(id="react-burger-menu-btn") WebElement menubtn;
	@FindBy(id="logout_sidebar_link") WebElement logoutbtn;
	
	public OverviewPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public void clickFinish() {
		finishbtn.click();
	}
	
	public void clickMenu() {
		menubtn.click();
	}
	
	public void clickLogout() {
		logoutbtn.click();
	}
	

}
