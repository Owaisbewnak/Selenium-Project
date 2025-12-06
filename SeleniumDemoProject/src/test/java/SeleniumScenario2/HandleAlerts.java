package SeleniumScenario2;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HandleAlerts {
	
	WebDriver driver = null;
	
	@Test
	public void handleAlertTest() throws InterruptedException {
		
		Assert.assertEquals(driver.getTitle(), "Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus");
		
		driver.findElement(By.linkText("Sign in")).click();
		Assert.assertEquals(driver.getTitle(), "Rediffmail - Free Email for Login with Secure Access");
		
		driver.findElement(By.id("login1")).sendKeys("owais@gmail.com");
		Thread.sleep(3000);
		
		driver.findElement(By.className("signin-btn")).click();
		Thread.sleep(3000);
		
		Alert alert = driver.switchTo().alert();
		Assert.assertEquals(alert.getText(), "Please enter your password");
		
		alert.accept();
		
		driver.findElement(By.id("password")).sendKeys("owais");
		Thread.sleep(3000);
		
		// Clear the Text from Username
		driver.findElement(By.id("login1")).clear();
		
		driver.findElement(By.className("signin-btn")).click();
		Alert alert1 = driver.switchTo().alert();
		Assert.assertEquals(alert1.getText(), "Please enter a valid user name");
		Thread.sleep(3000);
		
		alert.accept();
	}
	
	@BeforeMethod
	public void init() {

		System.getProperty("webdriver.chrome.driver", System.getProperty("usr.dir") + "\\Driver\\chromedriver.exe");

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));

		driver.get("https://www.rediff.com/");
	}

	@AfterMethod
	public void finish() {
		driver.quit();
	}
}
