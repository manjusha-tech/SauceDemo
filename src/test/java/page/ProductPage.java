package page;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {

	WebDriver driver;
	
	@FindBy(className="app_logo")
	WebElement title;
	
	@FindBy(className="shopping_cart_link")
	WebElement cartIcon;
	
	@FindBy(className="product_sort_container")
	WebElement pricesort;
	
	@FindBy(xpath="//button[text()='Add to cart']")
	List<WebElement> addtocart;
	
	public ProductPage(WebDriver driver)
	{
	this.driver = driver;
	PageFactory.initElements(driver,this);
	}
	
	public String getTitle() {
		return title.getText();
	}
	
	public boolean addtocartDisplayed() {
		return cartIcon.isDisplayed();
	}
	
	public void sortPrice() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));

		wait.until(ExpectedConditions.visibilityOf(pricesort));
		Select s = new Select(pricesort);
		s.selectByValue("lohi");
	}
	
	public void addAllProdcts() {
		for(WebElement e:addtocart) {
			e.click();
		}
	}
	
	public void openCart() {
		cartIcon.click();
	}
	
}
