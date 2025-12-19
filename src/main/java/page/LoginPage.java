package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	private WebDriver driver;
	
	private By usernameField = By.id("Email");
	private By passwordField = By.id("Password");
	private By loginButton = By.xpath("//button[text()='Log in']");
	
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public String getLoginPageTitle() {
		return driver.getTitle();
	}

	
	public void enterUsername(String email) {
		driver.findElement(usernameField).clear();
		driver.findElement(usernameField).sendKeys(email);
	}
	
	public void enterPassword(String password) {
		driver.findElement(passwordField).clear();
		driver.findElement(passwordField).sendKeys(password);
	}
	
	public void clickLogin() {
		driver.findElement(loginButton).click();
	}
}
