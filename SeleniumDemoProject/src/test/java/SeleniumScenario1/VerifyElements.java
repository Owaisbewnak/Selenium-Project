package SeleniumScenario1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class VerifyElements {

	WebDriver driver = null;
	
	@Test
	public void verifyElementEnableTest() {
		Assert.assertEquals(driver.getTitle(), "jQuery UI");
		
		// Click on Spinner
		driver.findElement(By.linkText("Spinner")).click();
		Assert.assertEquals(driver.getTitle(), "Spinner | jQuery UI");
		
		driver.switchTo().frame(driver.findElement(By.className("demo-frame")));
		
		// Verify Element Enable and Disable
		WebElement targetelement = driver.findElement(By.id("spinner"));
		WebElement disableBtn = driver.findElement(By.id("disable"));
		
		Assert.assertTrue(targetelement.isEnabled());
		System.out.println("Initial State is :: " + targetelement.isEnabled());
		
		disableBtn.click();
		Assert.assertFalse(targetelement.isEnabled());
		System.out.println("Element status after 1st click " + targetelement.isEnabled());
		
		disableBtn.click();
		Assert.assertTrue(targetelement.isEnabled());
		System.out.println("Element status after 2nd Click " + targetelement.isEnabled());
	}
	
	//@Test
	public void verifyDisplayedTest() {
		Assert.assertEquals(driver.getTitle(), "jQuery UI");
		
		// Click on show link 
		driver.findElement(By.linkText("Show")).click();
		Assert.assertEquals(driver.getTitle(), "Show | jQuery UI");
		
		driver.switchTo().frame(driver.findElement(By.className("demo-frame")));
		
		// Verify WebElement is displayed
		WebElement elementtoverify = driver.findElement(By.xpath("//div[@id='effect']/h3"));
		Assert.assertFalse(elementtoverify.isDisplayed());
		System.out.println("Element Initial Satate : " + elementtoverify.isDisplayed());
		
		driver.findElement(By.id("button")).click();
		Assert.assertTrue(elementtoverify.isDisplayed());
		System.out.println("Element Final Satate : " + elementtoverify.isDisplayed());

	}
	@BeforeMethod
	public void init() {

		System.getProperty("webdriver.chrome.driver",
				"C:\\Users\\owais\\eclipse-workspace\\SeleniumDemoProject\\Driver\\chromedriver.exe");

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));

		driver.get("https://jqueryui.com/");
	}

	@AfterMethod
	public void finish() {
		driver.quit();
	}
}
