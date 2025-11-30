package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class BaseTest {

	public static WebDriver driver;
	String baseUrl = "https://www.facebook.com";

	@BeforeTest
	public void setup() {
		// Launch Chrome
		driver = new ChromeDriver();

		// Maximize window
		driver.manage().window().maximize();

		// Open app URL
		driver.get(baseUrl);
	}

	@AfterTest
	public void teardown() {
		// Close browser after test
		if (driver != null) {
			driver.quit();
		}
	}
}