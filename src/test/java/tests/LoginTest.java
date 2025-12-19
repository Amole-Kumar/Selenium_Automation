package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import page.LoginPage;

public class LoginTest extends BaseTest {
	
	@Test
	public void testLogin() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.enterUsername("admin@yourstore.com");
		loginPage.enterPassword("admin");
		loginPage.clickLogin();
		
		System.out.println("Title of page is: " +driver.getTitle());
	//	Assert.assertEquals(loginPage.getLoginPageTitle(), "nopCommerce demo store. Login");
	}
}