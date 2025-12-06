package SeleniumScenario2;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HandleMulipleTabs {
	
	WebDriver driver = null;
	
	@Test
	public void getmultipleWindowHandleTest() throws InterruptedException {
		Assert.assertEquals(driver.getTitle(),"Facebook – log in or sign up" );
		driver.findElement(By.id("email")).sendKeys("owais1416@gmail.com");
		Thread.sleep(3000);
		
		// Verify Browser Window GUID
		String mainPageID = driver.getWindowHandle();
		System.out.println("Main Page Window ID :" + mainPageID );
		
		driver.findElement(By.linkText("Meta Pay")).click();
		
		Set<String> windowIds = driver.getWindowHandles();
		Iterator<String> itr = windowIds.iterator();
		
		String homePageID = itr.next();
		String MetaPageId = itr.next();
		
		driver.switchTo().window(MetaPageId);
		
		Assert.assertEquals(driver.getTitle(), "Meta Pay | Meta");
		String bannertext = driver.findElement(By.xpath("/html/body/div/div/div[5]/div[3]/div[2]/div/div[3]/p")).getText();
		System.out.println(bannertext);
		
		driver.close();
		Thread.sleep(3000);
		
		driver.switchTo().window(homePageID);
		
		Assert.assertEquals(driver.getTitle(),"Facebook – log in or sign up" );
		driver.findElement(By.id("email")).sendKeys("owais1416@gmail.com");
		Thread.sleep(3000);
	}
	
	//@Test
	public void getWindowIDTest() throws InterruptedException {
		Assert.assertEquals(driver.getTitle(),"Facebook – log in or sign up" );
		driver.findElement(By.id("email")).sendKeys("owais1416@gmail.com");
		Thread.sleep(3000);
		
		// Verify Browser Window GUID
		String mainPageID = driver.getWindowHandle();
		System.out.println("Main Page Window ID :" + mainPageID );
		
		// click link which open in same browser tab
		driver.findElement(By.linkText("Forgotten password?")).click();
		
		driver.findElement(By.id("identify_email")).sendKeys("owais@gmail.com");
		Thread.sleep(3000);
		
		// Verify Browser Window GUID
		String forgottenpasswordPageID = driver.getWindowHandle();
		System.out.println("Forgotten Password Page Window ID :" + forgottenpasswordPageID );
		
	}

	@BeforeMethod
	public void init() {

		System.getProperty("webdriver.chrome.driver", System.getProperty("usr.dir") + "\\Driver\\chromedriver.exe");

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));

		driver.get("https://www.facebook.com/");
	}

	@AfterMethod
	public void finish() {
		driver.quit();
	}
}
