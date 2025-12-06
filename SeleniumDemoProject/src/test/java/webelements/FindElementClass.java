package webelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FindElementClass {
	
	@Test
	public void findElementTest() {
		
	System.getProperty("webdriver.chrome.driver","C:\\Users\\owais\\eclipse-workspace\\SeleniumDemoProject\\Driver\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.rediff.com/");
		
		String expectedTitle = "Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus";
		String actualTitle = driver.getTitle();
		Assert.assertEquals(actualTitle, expectedTitle);
		
		WebElement signInLink = driver.findElement(By.linkText("Sign in"));
		signInLink.click();
		
		String expectedSignInTitle = "Rediffmail - Free Email for Login with Secure Access";
		String actualSignInTitle = driver.getTitle();
		Assert.assertEquals(actualSignInTitle, expectedSignInTitle);
		
		
	}

}
