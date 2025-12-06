package PilotProject;

import java.io.FileInputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class TestBaseClass {

	WebDriver driver  = null;
	Properties prop = null;
	
	public void selectValueFromDropDown(WebElement element,String nametitle) {
		//WebElement dropdown = driver.findElement(By.id("titleDropdown_id"));
		Select title = new Select(element);
		title.deselectByVisibleText(nametitle);
		
	}
	
	public void selectAppointmentDate() {

		String displayDate = driver.findElement(By.className(prop.getProperty("displayDate_class"))).getText();
		System.out.println("Display Date : " + displayDate);

		// Add 4 Days ahead date in display Date
		String appointmentDay = addInDisplayDate(displayDate);

		List<WebElement> allDates = driver.findElements(By.xpath(prop.getProperty("allDates_xpath")));
		boolean isDateSelected = false;
		for (WebElement date : allDates) {
			if (date.getText().equals(appointmentDay)) {
				date.click();
				isDateSelected = true;
			}
		}

		if (!isDateSelected) {
			driver.findElement(By.xpath(prop.getProperty("nextWeek_xpath"))).click();
			for (WebElement date : allDates) {
				if (date.getText().equals(appointmentDay)) {
					date.click();
				}
			}
		}
	}

	public String addInDisplayDate(String displayDate) {
		// Display Date Format --- Sat, 16 Mar

		SimpleDateFormat dateFormat = new SimpleDateFormat("EEE, d MMM");
		String newDate = null;

		try {
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(dateFormat.parse(displayDate));

			// Add 4 days
			calendar.add(Calendar.DAY_OF_MONTH, 5);
			newDate = dateFormat.format(calendar.getTime());
			System.out.println("New Date : " + newDate);

		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return newDate;
	}

	// Sample
	public String findNumberInDisplayDate(String displayDate) {
		// Sat, 16 Mar
		String pattern = "\\d+"; // Match one or more digits

		// Create a Pattern Object
		Pattern p = Pattern.compile(pattern);

		// Create a Matcher object
		Matcher m = p.matcher(displayDate);
		while (m.find()) {
			System.out.println("Number Date : " + m.group());

		}

		return m.group();
	}

	
	public void datePickerFromSlidingCalender(String suplliedDate) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		
		try {
			Date dateYear = dateFormat.parse(suplliedDate);
			Date currentDate = new Date();
			
			String year = new SimpleDateFormat("yyyy").format(dateYear);
			String month = new SimpleDateFormat("MMM").format(dateYear);
			
			String appDate = month + " " + year;
			System.out.println("Supplied Month and Year : " + appDate);
			
			driver.findElement(By.id(prop.getProperty("calenderPreferedDate1_id"))).click();
			
			String monthYearDisplayed = driver.findElement(By.xpath(prop.getProperty("calenderPreferedDate1Title_xpath"))).getText();
			System.out.println("Getting Calender Month and Year : " + monthYearDisplayed);
			
			while (!appDate.equals(monthYearDisplayed)) {
				
				//Click on Forward and Backward
				if (dateYear.compareTo(currentDate)==1) {
					//click on forward 
					driver.findElement(By.xpath(prop.getProperty("forwardCalenderClick_xpath"))).click();
				} else if (dateYear.compareTo(currentDate)==-1) {
					
					//click on backward
					driver.findElement(By.xpath(prop.getProperty("backwardCalenderClick_xpath")));
				}	
				
				monthYearDisplayed = driver.findElement(By.xpath(prop.getProperty("calenderPreferedDate1Title_xpath"))).getText();
				System.out.println("Display Month and Year in Loop : " + monthYearDisplayed);
			}
			
			// Select Day 
			String Day = new SimpleDateFormat("d").format(dateYear);
			System.out.println("Supplied Date Day : " + Day);
			
			WebElement calenderDay = driver.findElement(By.xpath("//a[text()='" + Day + "']"));
			calenderDay.click();
			
			
		} catch (ParseException e) {
			e.printStackTrace();
		}
	}
	
	public void datePickerFromDropDownCalender(String suplliedDate) {
		 SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		 
		 try {
			Date dob_year = dateFormat.parse(suplliedDate);
			
			String year = new SimpleDateFormat("yyyy").format(dob_year);
			System.out.println("Supplied Date Year : " + year);
			
			driver.findElement(By.id(prop.getProperty("dobCalender_id"))).click();
			WebElement calenderYear = driver.findElement(By.xpath(prop.getProperty("dobCalenderYear_Xpath")));
			selectFromDropDown(calenderYear, year);

			
			String month = new SimpleDateFormat("MMM").format(dob_year);
			System.out.println("Supllied Date Month : " + month);
			
			// Select Month
			WebElement calenderMonth = driver.findElement(By.id(prop.getProperty("dobCalenderMonth_Xpath")));
			selectFromDropDown(calenderMonth,month);
			
			// Select Day 
			String Day = new SimpleDateFormat("d").format(dob_year);
			System.out.println("Supllied Date Day : " + Day);
			 
			WebElement calenderDay = driver.findElement(By.xpath("//a[text()='"+ Day + "']"));
			calenderDay.click();
			
			
			
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void selectFromDropDown(WebElement element, String selectable) {
		Select dropdown = new Select(element);
		dropdown.selectByVisibleText(selectable); 
	}
	
	public void dismissAlert() {
		Alert alert = driver.switchTo().alert();
		
		alert.dismiss();
	}
	
	@BeforeMethod
	public void init() {

		System.getProperty("webdriver.chrome.driver", System.getProperty("usr.dir") + "\\Driver\\chromedriver.exe");

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		
		 prop = new Properties();
		try {
			FileInputStream fStream = new FileInputStream(System.getProperty("user.dir") + "//src//test//resources//sakrahospital_bookAppoinment.properties");
			prop.load(fStream);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	

	@AfterMethod
	public void finish() {
		driver.quit();
	}
	
	public void  waitforWebPageToLoad() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		int i =0;
		
		while (i !=10) {
			String state = (String) js.executeScript("return document.readyState;");
			System.out.println(state);
			
			if (state.equals("complete"))
				break;
			else
				wait(2);
			
			i++;
		}
		
		// check for jQuery status
		i=0;
		while(i !=10) {
			Long d = (Long) js.executeScript("return jQuery.active;");
			System.out.println(d);
			if (d.longValue() == 0)
				break;
			else 
				wait(2);
			i++;
		}
	}
	
	public void wait (int time) {
		try {
			Thread.sleep(time * 1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	}
