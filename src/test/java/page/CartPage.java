package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {

	WebDriver driver;
	
	@FindBy(xpath="//span[text()='Your Cart']")
	WebElement carttitle;
	
	@FindBy(xpath="//button[text()='Remove']")
	WebElement removetitle;
	
	@FindBy(id="checkout")
	WebElement checkoutbtn;
	
	public CartPage(WebDriver driver)
	{
	this.driver = driver;
	PageFactory.initElements(driver,this);
	}
	
	public boolean verifyTitle() {
		return carttitle.isDisplayed();
	}
	
	public boolean verifyRemove() {
		return removetitle.isDisplayed();
	}
	
	public void clickCheckOut() {
		checkoutbtn.click();
	}
}
