package SeleniumScenario3;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HandleJavaScriptExecutor {
 
	WebDriver driver = null;
	
	@Test
	public void HandleJSTest() throws InterruptedException {
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		//Open WebSite
		js.executeScript("window.location='https://www.rediff.com'");
		
		// Verify the Title
		String pageTitle = (String) js.executeScript("return document.title");
		Assert.assertEquals(pageTitle, "Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus");
		
		// Perform click operation 
		WebElement moneyBtn = driver.findElement(By.linkText("Sign in"));
		js.executeScript("arguments[0].click();", moneyBtn);
		
		// Perform type operation
		WebElement textBtn = driver.findElement(By.id("login1"));
		js.executeScript("arguments[0].value='test@123'", textBtn);
		
		Thread.sleep(5000);
		
		// Scroll webpage upto coordinates
		js.executeScript("window.scrollBy(0,10000)");
		
		// Scroll to WebElement 
		WebElement Btn = driver.findElement(By.linkText("Terms of use"));
		js.executeScript("arguments[0] .scrollIntoView(true)" , Btn);
		
		Thread.sleep(5000);
		
		
		
	}
	
	@BeforeMethod
	public void init() {

		System.getProperty("webdriver.chrome.driver", System.getProperty("usr.dir") + "\\Driver\\chromedriver.exe");

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));

		//driver.get("https://money.rediff.com/index.html?_gl=1*ue2u9l*_ga*MjEyNDkyMTAyMi4xNzYxNjMzNDg5*_ga_3FM4PW27JR*czE3NjE2MzM0ODgkbzEkZzAkdDE3NjE2MzM0ODkkajU5JGwwJGgw");
	}

	@AfterMethod
	public void finish() {
		driver.quit();
	}
}
