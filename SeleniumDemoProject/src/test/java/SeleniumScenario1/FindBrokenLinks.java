package SeleniumScenario1;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FindBrokenLinks {

	WebDriver driver = null;
	
	@Test
	public void findBrokenLinksTest() throws IOException {
		
		// All the Links on WebPage
		List<WebElement> allLinks = driver.findElements(By.tagName("a"));
		System.out.println("Total Number of Links :: " + allLinks.size());
		
		// Click Each Link to Verify Links Status. 200 - Success, 404 - Broken Links 
		for (WebElement link : allLinks) {
			String linkURL = link.getAttribute("herf");
			VerifyLinkStatus.VerifyLink(linkURL);
		}
		
		System.out.println("Total Number of Invalid Links");
		VerifyLinkStatus.getInvalidLinkCount();
	}
	
	@BeforeMethod
	public void init() {

		System.getProperty("webdriver.chrome.driver",
				"C:\\Users\\owais\\eclipse-workspace\\SeleniumDemoProject\\Driver\\chromedriver.exe");

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));

		//driver.get("https://edition.cnn.com/");
		driver.get("https://www.rediff.com/");
	}

	@AfterMethod
	public void finish() {
		driver.quit();
	}
}
