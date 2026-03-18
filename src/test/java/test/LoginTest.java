package test;

import org.testng.annotations.Test;
import base.BaseClass;
import utilities.ExcelUtils;

public class LoginTest extends BaseClass {

	@Test
	public void login() {
		String path = "C:\\Users\\manju\\OneDrive\\Desktop\\TestBook.xlsx";
		String sheet = "Sheet1";

		int rowCount = ExcelUtils.getRowCount(path, sheet);

			for(int i = 1; i <= rowCount; i++) {
		
				String uname = ExcelUtils.getCellValue(path, sheet, i, 0);
				System.out.println("Username : "+uname);
				
				String pswd  = ExcelUtils.getCellValue(path, sheet, i, 1);
				System.out.println("Password : "+pswd);
				
				lp.setValues(uname, pswd);
				lp.loginsubmit();
		
				String actualurl = driver.getCurrentUrl();
				String expectedurl = "https://www.saucedemo.com/inventory.html";
		
				if(actualurl.equals(expectedurl)) {
		
					System.out.println("PASS");
		
					// stop loop once login success
					break;
		
				}
				else {
		
					System.out.println("FAIL");
		
					// clear fields for next iteration
					driver.navigate().refresh();
				}
			}
	}
}
