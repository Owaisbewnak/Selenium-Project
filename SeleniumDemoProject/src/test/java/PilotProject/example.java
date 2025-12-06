package PilotProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class example {
	WebDriver driver = null;

	@Test
	public void test() {
		
		Assert.assertEquals(driver.getTitle(), "Top Doctors In Bangalore | General Physicians In Bangalore | Instant Appointment");
		driver.findElement(By.id("open-popup-btn261")).click();
	}


@BeforeMethod
public void init() {

	System.getProperty("webdriver.chrome.driver", System.getProperty("usr.dir") + "\\Driver\\chromedriver.exe");

	driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));

	driver.get("https://www.sakraworldhospital.com/doctors");
}

@AfterMethod
public void finish() {
	driver.quit();
}
}