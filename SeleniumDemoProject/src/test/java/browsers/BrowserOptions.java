package browsers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.firefox.ProfilesIni;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BrowserOptions {

	@Test
	public void chromeBrowserProfiling() throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		
		// set binary
		//options.setBinary("path/to/chrome/binary");
		
		// Start Chrome maximized
		options.addArguments("--start-maximized");
		
		// Specific Profile
		options.addArguments("--user-data-dir=C:\\Users\\owais\\AppData\\Local\\Google\\Chrome\\User Data\\Profile 12");
			System.getProperty("webdriver.chrome.driver","C:\\Users\\owais\\eclipse-workspace\\SeleniumDemoProject\\Driver\\chromedriver.exe");
			ChromeDriver driver = new ChromeDriver(options);
		
			Thread.sleep(10000);
			// Open the Facebook webpage
			driver.get("https://www.facebook.com/");
			
			// verify the Title
			String title = driver.getTitle();
			Assert.assertEquals(title, "Facebook – log in or sign up");
			
			driver.quit();
			
		}
	
	@Test
	public void firefoxBrowserProfiling() throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\owais\\eclipse-workspace\\SeleniumDemoProject\\Driver\\geckodriver.exe");
		
		FirefoxOptions options = new FirefoxOptions();
		ProfilesIni profiles = new ProfilesIni();
		//String profilePath = "C:\\Users\\owais\\AppData\\Roaming\\Mozilla\\Firefox\\Profiles\\781w02ns.TestUser";
		
		FirefoxProfile ffprofile = profiles.getProfile("TestUser");
		options.setProfile(ffprofile);
		
		WebDriver driver = new FirefoxDriver(options);
		Thread.sleep(10000);
		
		// Open the Facebook webpage
		driver.get("https://www.facebook.com/");
		
		// verify the Title
		String title = driver.getTitle();
		Assert.assertEquals(title, "Facebook – log in or sign up");
		
		driver.quit();
	}
	
	public void edgeBrowserProfiling() {
		
	}
}
