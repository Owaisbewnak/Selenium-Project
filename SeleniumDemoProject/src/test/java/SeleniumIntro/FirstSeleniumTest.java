package SeleniumIntro;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class FirstSeleniumTest {
	
	//@Test
	public void OpenSiteInChrome () {
		
		// Set the path to the ChromeDriver executable
		System.getProperty("webdriver.chrome.driver","C:\\Users\\owais\\eclipse-workspace\\SeleniumDemoProject\\Driver\\chromedriver.exe");
		
		// Create a new Instance of the ChromeDriver
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com");
	}
	
	@Test
	public void OpenSiteInFirefox () {
		
		// Set the path to the ChromeDriver executable
		System.getProperty("webdriver.gecko.driver","C:\\Users\\owais\\eclipse-workspace\\SeleniumDemoProject\\Driver\\geckodriver.exe");
		
		// Create a new Instance of the ChromeDriver
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.get("https://www.cnn.com");
		driver.quit();
	}

}
