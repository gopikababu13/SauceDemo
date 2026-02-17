package pagePackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {

	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a") WebElement cart;
	@FindBy(name="checkout") WebElement checkout;
	
	
	public CheckoutPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public void clickCart() {
		cart.click();
	}
	
	public void clickCheckout() {
		checkout.click();
	}
}
