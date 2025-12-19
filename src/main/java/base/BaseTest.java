package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


public class BaseTest {
	protected WebDriver driver;
	
	
	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		String Url="https://admin-demo.nopcommerce.com/login";
		driver.get(Url);
		System.out.println("Browser Launched and Navigated to "+Url);
		
	}
	
    @AfterMethod
	public void tearDown() {
		if (driver != null) {
		//	driver.quit();
		//	System.out.println("Browser Closed");
		}
	}
}
