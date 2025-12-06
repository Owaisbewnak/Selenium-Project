package browsers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SeleniumMultipleBrowsers {
	
/*	
* Test Case : Open the Facebook and verify Home Page Title
* Execute Test in Multiple browser - Chrome,Firefox,Opera,Safari,IE....
*/


	@Test
	public void openInchrome() throws InterruptedException {
		System.getProperty("webdriver.chrome.driver","C:\\Users\\owais\\eclipse-workspace\\SeleniumDemoProject\\Driver\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		// Open the Facebook webpage
		driver.get("https://www.facebook.com/");
		
		// verify the Title
		String title = driver.getTitle();
		Assert.assertEquals(title, "Facebook – log in or sign up");
		
		Thread.sleep(3000);
		driver.quit();
		
	}
	
	@Test
	public void openInFirefox() throws InterruptedException {
		System.getProperty("webdriver.chrome.driver","C:\\Users\\owais\\eclipse-workspace\\SeleniumDemoProject\\Driver\\geckodriver.exe");
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		
		// Open the Facebook webpage
		driver.get("https://www.facebook.com/");
		
		// verify the Title
		String title = driver.getTitle();
		Assert.assertEquals(title, "Facebook – log in or sign up");
		
		Thread.sleep(3000);
		driver.quit();
		
	}


}
	
