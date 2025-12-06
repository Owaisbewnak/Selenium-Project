package webelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LocatorsDemo {
	
	/*
	 * Test Case -- Verify Rediff SignIn Functionality
	 * 1. Open Rediff
	 * 2. Verify Rediff Page Title
	 * 3. Click on Sign In
	 * 4. Verify web Page Title
	 * 5. Enter User Name And password
	 * 6. Click Sign in Button
	 * 7. verify page Title
	 */
	
	@Test
	public void verifyRediffSignIn() throws InterruptedException {
		System.getProperty("webdriver.chrome.driver","C:\\Users\\owais\\eclipse-workspace\\SeleniumDemoProject\\Driver\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		// 1. Open Rediff
		driver.get("https://www.rediff.com/");
		
		// 2. Verify Rediff Page Title
		String expectTitle = "Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus";
		String actualTitle = driver.getTitle();
		Assert.assertEquals(actualTitle, expectTitle);
		
		// 3. Click on Sign In 
		WebElement signInLink = driver.findElement(By.linkText("Sign in"));
		signInLink.click();
		
		// 4. Verify Web Page Title
		
		String expectSignInTitle = "Rediffmail - Free Email for Login with Secure Access";
		String actualSignInTitle = driver.getTitle();
		Assert.assertEquals(actualSignInTitle, expectSignInTitle);
		
		// 5. Enter the User Name and Password 
		WebElement userNameTxtBox = driver.findElement(By.id("login1"));
		WebElement userPasswordTxtBox = driver.findElement(By.id("password"));
		userNameTxtBox.sendKeys("owaisbewnak1416@gmail.com");
		Thread.sleep(4000);
		userPasswordTxtBox.sendKeys("Test@1234");
		Thread.sleep(4000);
		
		// 6. Click on Sign In Button 
		WebElement signInBtn = driver.findElement(By.name("proceed"));
		signInBtn.click();
		
		// 7. verify page title
		String expectSigInTitle = "Rediffmail - Free Email for Login with Secure Access";
		String actualSigInTitle = driver.getTitle();
		Assert.assertEquals(actualSigInTitle, expectSigInTitle);
		
		driver.quit();
		
		
	}

}
