package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;

public class ProductTest extends BaseClass {

	@Test(priority=1)
	public void verifySwagTitle() {
		Assert.assertEquals(pp.getTitle(), "Swag Labs");
	}
	
	@Test(priority=2)
	public void verifyAddtoCart() {
		Assert.assertTrue(pp.addtocartDisplayed());
	}
	
	@Test(priority=3)
	public void selectPriceOrder() {
		pp.sortPrice();
	}
	
	@Test(priority=4)
	public void addProductstoCart() {
		pp.addAllProdcts();
	}
	
	@Test(priority=5)
	public void OpenCart() {
		pp.openCart();
	}
	
}
