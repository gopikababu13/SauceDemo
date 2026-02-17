package pagePackage;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {

	WebDriver driver;
	
	@FindBy(xpath="//button[text()=\"Add to cart\"]") List<WebElement> cart;
	@FindBy(xpath="//div[@data-test=\"inventory-item-name\"]") List<WebElement> productsname;
	
	
	
	public ProductPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public void clickCart() {
		for(WebElement items:cart) {
		items.click();
	}
	}
	
	public void display() {
		for(WebElement items:productsname) {
			System.out.println(items.getText());
	}
	}
	
	}

