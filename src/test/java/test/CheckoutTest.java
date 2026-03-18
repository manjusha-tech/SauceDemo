package test;

import org.testng.annotations.Test;

import base.BaseClass;

public class CheckoutTest extends BaseClass {

	@Test
	public void fillFormDetails() {
		cop.formDetails("Manjusha", "Vijayan", "686660");
	}
	
	@Test
	public void clickFinish() {
		cop.finishClick();
	}
	
	@Test
	public void logoutSite() {
		cop.logout();
	}
}
