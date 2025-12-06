package SeleniumScenario2;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HandleMouseHover {
	
	WebDriver driver = null;
	
	@Test
	public void performMouseHoverTest() throws InterruptedException {
		
		Assert.assertEquals(driver.getTitle(), "American Golf");
		
		// Perform Mouse Hover 
		List<WebElement> menu = driver.findElements(By.xpath("//*[@class='ag_menu group relative']"));
		int counter = 0;
		for (WebElement link : menu) {
			System.out.println("Link Number :" + counter + "Menu Tittle :" + link.getText());
			counter ++;	
		}
		
		WebElement golfclubs = menu.get(2);
		WebElement golfclothing = menu.get(3);
		WebElement golfshoes = menu.get(4);
		WebElement golfballs = menu.get(5);
		
		Actions action = new Actions(driver);
		action.moveToElement(golfclubs).build().perform();
		Thread.sleep(3000);
		
		action.moveToElement(golfclothing).build().perform();
		Thread.sleep(3000);
		
		action.moveToElement(golfshoes).build().perform();
		Thread.sleep(3000);
		
		//action.moveToElement(golfballs).build().perform();
		//Thread.sleep(3000);
		
		driver.findElement(By.xpath("//*[@id=\"header-container\"]/div[2]/header/div[3]/ul/div[5]/div/div/div/div[1]/div[4]/ul/li[3]/a")).click();
		Assert.assertEquals(driver.getTitle(), "adidas Golf Shoes | adidas Golf Trainers | American Golf");
		Thread.sleep(3000);
		
		
	}

	@BeforeMethod
	public void init() {

		System.getProperty("webdriver.chrome.driver", System.getProperty("usr.dir") + "\\Driver\\chromedriver.exe");

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));

		driver.get("https://www.americangolf.co.uk/en/");
	}

	@AfterMethod
	public void finish() {
		driver.quit();
	}
}
