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

public class WebTable {
	
	WebDriver driver = null;
	
	@Test
	public void webTableOpertionsTest() {
	
		//Assert.assertEquals(driver.getTitle(), "BSE: 85,008.07 | NSE: 26,069.85 - Live Stock Market | Share Prices | Mutual Fund India | Stock Market: Stock Market Today | Share Market Today - Rediff MoneyWiz");
		
		//Open NCE Indices 
	    driver.findElement(By.linkText("More NSE Indices >")).click();
	    Assert.assertEquals(driver.getTitle(), "NSE Indices. BSE, NSE, Stock quotes, share market, stock market, stock tips: Rediff Stocks");
		
		System.out.println("*****************Get Number of Rows**********************");
		
		// Display Number of Rows 
		List<WebElement> tableRows = driver.findElements(By.xpath("//*[@class='dataTable']/tbody/tr"));
		System.out.println("Total Number of Rows : " + tableRows.size());
		
		System.out.println("*******************Get Number of Columns********************");
		
		// Get Number of Columns 
		List<WebElement> tableColumn =driver.findElements(By.xpath("//*[@class='dataTable']/thead/tr/th"));
		System.out.println("Total Number of Column : " + tableColumn.size() );
		
		System.out.println("*******************Get Fifth Row ********************");
		
		// Get specific Row 
		List<WebElement> fifthRow = driver.findElements(By.xpath("//*[@class='dataTable']/tbody/tr[5]/td"));
		for (WebElement rowIteam : fifthRow) {
			System.out.println(rowIteam.getText());
		}
		
		System.out.println("******************* Get Data of a Column  ********************");
		
		// Get Data of Column 
		List<WebElement> firstColumn = driver.findElements(By.xpath("//*[@class='dataTable']/tbody/tr/td[1]"));
		for (WebElement webElement : firstColumn) {
			System.out.println(webElement.getText());	
		}
		
		System.out.println("******************* Get Data of the Complete Row  ********************");
		
		// Get the Complete Data 
		List<WebElement> allRows = driver.findElements(By.xpath("//*[@class='dataTable']/tbody/tr"));
		for (WebElement row : allRows) {
			System.out.println(row.getText());
		}
		
		System.out.println("******************* Get Data of Specific Row   ********************");
		
		// Get Data From Specific Cell 
		String cellValue = driver.findElement(By.xpath("//*[@class='dataTable']/tbody/tr[8]/td[3]")).getText();
		System.out.println(cellValue);;
	}

	@BeforeMethod
	public void init() {

		System.getProperty("webdriver.chrome.driver", System.getProperty("usr.dir") + "\\Driver\\chromedriver.exe");

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));

		driver.get("https://money.rediff.com/index.html?_gl=1*ue2u9l*_ga*MjEyNDkyMTAyMi4xNzYxNjMzNDg5*_ga_3FM4PW27JR*czE3NjE2MzM0ODgkbzEkZzAkdDE3NjE2MzM0ODkkajU5JGwwJGgw");
	}

	@AfterMethod
	public void finish() {
		driver.quit();
	}
}
