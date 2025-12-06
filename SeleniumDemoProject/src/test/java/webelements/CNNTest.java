package webelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CNNTest {

	@Test
	public void testStyleLink() {
		
System.getProperty("webdriver.chrome.driver","C:\\Users\\owais\\eclipse-workspace\\SeleniumDemoProject\\Driver\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://edition.cnn.com/");
		Assert.assertEquals(driver.getTitle(), "Breaking News, Latest News and Videos | CNN");
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		driver.findElement(By.xpath("//*[@id=\"pageHeader\"]/div/div/div[1]/div[1]/nav/div/div[7]/a")).click();
		Assert.assertEquals(driver.getTitle(), "CNN Style - Fashion, beauty, design, art, architecture and luxury | CNN");
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		driver.quit();
	}
}
