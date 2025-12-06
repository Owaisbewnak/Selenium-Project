package SeleniumScenario3;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Example {

	WebDriver driver = null;
	
	@Test
	public void test() {
		Assert.assertEquals(driver.getTitle(), "Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus");
		driver.findElement(By.linkText("Money")).click();
		WebElement btn = driver.findElement(By.linkText("More NSE Indices >"));
		btn.click();
		
		//Assert.assertEquals(driver.getTitle(), "BSE: 84,997.13 | NSE: 26,053.90 - Live Stock Market | BSE NSE Share Prices | Mutual Fund India | Stock Market: Stock Market Today | Share Market Today - Rediff MoneyWiz");
		//driver.findElement(By.xpath("//*[@id=\"div_nseindices\"]/p/a")).click();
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
