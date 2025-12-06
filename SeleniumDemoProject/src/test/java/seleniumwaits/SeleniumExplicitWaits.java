package seleniumwaits;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SeleniumExplicitWaits {

	public WebDriver driver = null;

	@BeforeMethod
	public void setUp() {
		System.getProperty("webdriver.chrome.driver",
				"C:\\Users\\owais\\eclipse-workspace\\SeleniumDemoProject\\Driver\\chromedriver.exe");

		driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("file:///C:/Users/owais/Downloads/ExplicitWait.html");
	}

	@AfterMethod
	public void finish() {
		driver.quit();
	}

	@Test
	public void verifyAlert() {
		WebElement alertbtn = driver.findElement(By.id("alert"));
		alertbtn.click();

		// Explicit Waits
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(1));
		wait.until(ExpectedConditions.alertIsPresent());

		// Accept the alert
		driver.switchTo().alert().accept();
	}

	@Test
	public void veryTextPresent() {
		WebElement txtbtn = driver.findElement(By.id("populate-text"));
		txtbtn.click();

		WebElement targetText = driver.findElement(By.className("target-text"));

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(1));
		wait.until(ExpectedConditions.textToBePresentInElement(targetText, "Selenium Webdriver"));

	}
	
	@Test
	public void verifyButtonAvailableTest() {
		WebElement Btn = driver.findElement(By.id("display-other-button"));
		Btn.click();
		
		WebElement clickableBtn = driver.findElement(By.id("hidden"));
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(1));
		wait.until(ExpectedConditions.elementToBeClickable(clickableBtn));
		
		clickableBtn.click();
		
	}
	
	@Test
	public void verifyElementEnableTest() {
		WebElement Btn = driver.findElement(By.id("enable-button"));
		Btn.click();
		
		WebElement clickableBtn = driver.findElement(By.id("disable"));
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(1));
		wait.until(ExpectedConditions.elementToBeClickable(clickableBtn));
		
		clickableBtn.click();
	}
	@Test
	public void verifyElementSelectedTest() {
		WebElement Btn = driver.findElement(By.id("checkbox"));
		Btn.click();
		
		WebElement checkBox = driver.findElement(By.id("ch"));
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(1));
		wait.until(ExpectedConditions.elementToBeSelected(checkBox));
	}
}