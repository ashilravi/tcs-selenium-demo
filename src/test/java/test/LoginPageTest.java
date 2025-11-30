package test;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class LoginPageTest extends BaseTest {

	@Test(description = "Verify page title")
	public void pageTitleValidation() {
		String expectedResult = "Facebook – log in or sign up";
		String actualResult = driver.getTitle();

		Reporter.log("Expected Result: " + expectedResult);
		Reporter.log("Actual Result: " + actualResult);

		assertTrue(expectedResult.equals(actualResult), "Page title validation failed!");
	}

	@Test(description = "Verify welcome message text")
	public void welcomeMessageValidation() {
		String expectedResult = "Facebook helps you connect and share with the people in your life.";
		String actualResult = driver.findElement(By.xpath("//h2[@class='_8eso']")).getText();

		Reporter.log("Expected Result: " + expectedResult);
		Reporter.log("Actual Result: " + actualResult);

		assertTrue(expectedResult.equals(actualResult), "Welcome message validation failed!");
	}

	@Test
	public void inboxPlaceholderValidation() {
		String expectedResult = "Email address or phone number";
		String actualResult = driver.findElement(By.id("email")).getAttribute("placeholder");

		Reporter.log("Expected Result: " + expectedResult);
		Reporter.log("Actual Result: " + actualResult);

		assertTrue(expectedResult.equals(actualResult), "Inbox placeholder validation failed!");
	}

	@Test
	public void passwordPlaceholderValidation() {
		String expectedResult = "Password";
		String actualResult = driver.findElement(By.id("pass")).getAttribute("placeholder");

		Reporter.log("Expected Result: " + expectedResult);
		Reporter.log("Actual Result: " + actualResult);

		assertTrue(expectedResult.equals(actualResult), "Password placeholder validation failed!");
	}
}