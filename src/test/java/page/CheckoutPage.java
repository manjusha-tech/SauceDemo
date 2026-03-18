package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {

	WebDriver driver;
	
	@FindBy(id="first-name")
	WebElement firstname;
	
	@FindBy(id="last-name")
	WebElement lastname;
	
	@FindBy(id="postal-code")
	WebElement postalcode;
	
	@FindBy(id="continue")
	WebElement contbtn;
	
	@FindBy(id="finish")
	WebElement finishBtn;
	
	@FindBy(id="react-burger-menu-btn")
	WebElement menuBtn;
	
	@FindBy(id="logout_sidebar_link")
	WebElement logout;
	
	public CheckoutPage(WebDriver driver)
	{
	this.driver = driver;
	PageFactory.initElements(driver,this);
	}
	
	public void formDetails(String f, String l, String z) {
		firstname.sendKeys(f);
		lastname.sendKeys(l);
		postalcode.sendKeys(z);
		contbtn.click();
	}
	
	public void finishClick() {
		finishBtn.click();
		logout.click();
	}
	
	public void logout() {
		menuBtn.click();
		
	}
}
