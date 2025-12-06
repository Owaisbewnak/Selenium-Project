package seleniumwaits;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HardCodeWaits {

	
	/*
	 * Test Case --Google Search Test Case 
	 */
	
	@Test
	public void googleSearchTest() throws InterruptedException {
		
System.getProperty("webdriver.chrome.driver","C:\\Users\\owais\\eclipse-workspace\\SeleniumDemoProject\\Driver\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		// Google Home Page 
		driver.get("https://www.google.com/webhp?hl=en&sa=X&ved=0ahUKEwj-qaf_waCQAxUpTWwGHTcbDpgQPAgJ");
		
		// Type in Search Box
		WebElement searchBox = driver.findElement(By.xpath("//textarea[@title='Search' and @role='combobox']"));
		searchBox.sendKeys("Selenium Webdriver");
		Thread.sleep(4000);
		
		// click third search result
		WebElement searchResult = driver.findElement(By.xpath("//li[@role='presentation'][3]"));
		searchResult.click();
		Thread.sleep(3000);
		
		driver.quit();
	}
}

