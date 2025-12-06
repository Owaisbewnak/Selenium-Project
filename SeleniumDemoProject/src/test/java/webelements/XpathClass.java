package webelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class XpathClass {
	
	@Test
	public void absoluteXpath() {
System.getProperty("webdriver.chrome.driver","C:\\Users\\owais\\eclipse-workspace\\SeleniumDemoProject\\Driver\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.rediff.com/");
		
		driver.findElement(By.linkText("Sign in")).click();
		driver.findElement(By.xpath("//input[@id='login1']")).sendKeys("owais@gmail.com");
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		//driver.findElement(By.xpath("/html/body/div/div/div/a/img")).click();
		driver.findElement(By.xpath("//div/a/img")).click();
		
		Assert.assertEquals(driver.getTitle(), "Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus");
		
		driver.quit();
	}

}
