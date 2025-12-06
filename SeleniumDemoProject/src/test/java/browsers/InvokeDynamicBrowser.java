package browsers;

import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.firefox.ProfilesIni;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class InvokeDynamicBrowser {
	/*
	 * Test Case : Open the Selenium official site and verify Home Page Title
	 * 
	 * Test Case 2 : Open the Yahoo and verify Home Page Title
	 * 
	 */
	public WebDriver driver = null;

	@Parameters("browser")
	@BeforeMethod
	public void openBrowser(String browser) {

		if (browser.equalsIgnoreCase("chrome")) {
			System.getProperty("webdriver.chrome.driver",
					"C:\\Users\\owais\\eclipse-workspace\\SeleniumDemoProject\\Driver\\chromedriver.exe");
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--start-maximized","--disable-infobars");
			options.addArguments("--disable-extensions");
			
			// use proxy 
			/*
			Proxy proxy = new Proxy();
			proxy.setHttpProxy("proxy.example.com:8080");
			options.setCapability("proxy", proxy);
			*/
			
			options.addArguments("--incognito");
			options.addArguments("--disable-notifications");
			options.addArguments("ignore-certificate-errors");
			
			driver = new ChromeDriver(options);
		} else if (browser.equalsIgnoreCase("firefox")) {
			System.getProperty("webdriver.chrome.driver",
					"C:\\Users\\owais\\eclipse-workspace\\SeleniumDemoProject\\Driver\\geckodriver.exe");
			FirefoxOptions options = new FirefoxOptions();
		
			ProfilesIni profiles = new ProfilesIni();
			
			
			FirefoxProfile ffprofile = profiles.getProfile("TestUser");
			ffprofile.setPreference("dom.webnotifications.enabled", false);
			ffprofile.setAcceptUntrustedCertificates(true);
			ffprofile.setAssumeUntrustedCertificateIssuer(false);
			
			
			//use proxy
			
			/*ffprofile.setPreference("network.proxy.type", 1);
			ffprofile.setPreference("network.proxy.socks", "proxy.example.com");
			ffprofile.setPreference("network.proxy.socks_port", 8080);*/
			
			
			options.setProfile(ffprofile);
			
			
			driver = new FirefoxDriver(options);
		} else if (browser.equalsIgnoreCase("edge")) {
			System.getProperty("webdriver.chrome.driver",
					"C:\\Users\\owais\\eclipse-workspace\\SeleniumDemoProject\\Driver\\msedgedriver.exe");
			driver = new EdgeDriver();
		} else {
			System.getProperty("webdriver.chrome.driver",
					"C:\\Users\\owais\\eclipse-workspace\\SeleniumDemoProject\\Driver\\chromedriver.exe");
			driver = new ChromeDriver();
		}
		driver.manage().window().maximize();

	}

	@AfterMethod
	public void quitBrowser() {
		driver.quit();
	}
	@Test
	public void verifyCACertError() throws InterruptedException {
		driver.get("https://expired.badssl.com");
		Thread.sleep(3000);
	}

	//@Test
	public void verifySeleniumSite() throws InterruptedException {

		// Open the Facebook webpage
		driver.get("https://www.selenium.dev/");

		// verify the Title
		String title = driver.getTitle();
		Assert.assertEquals(title, "Selenium");

		Thread.sleep(3000);

	}

	@Test
	public void verifyMavenSite() throws InterruptedException {

		// Open the Facebook webpage
		driver.get("https://maven.apache.org/");

		// verify the Title
		String title = driver.getTitle();
		Assert.assertEquals(title, "Welcome to Apache Maven – Maven");

		Thread.sleep(3000);

	}

}
