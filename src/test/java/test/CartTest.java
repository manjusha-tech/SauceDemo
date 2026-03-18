package test;

import org.testng.annotations.Test;

import base.BaseClass;

public class CartTest extends BaseClass {

	@Test
	public void verifyCartTitle() {
		cp.verifyTitle();
	}
	
	@Test
	public void verifyRemoveText() {
		cp.verifyRemove();
	}
	
	@Test
	public void clickCheckOutBtn() {
		cp.clickCheckOut();
	}
}
