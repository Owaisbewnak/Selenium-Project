package PilotProject;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BookAppointmentOnDemand extends TestBaseClass {
	
	

	
	@Test
	public void bookAppointmentTest() {

		// Open Website
		driver.get(prop.getProperty("url"));
		waitforWebPageToLoad();

		// Open Doctor Appointment Page
		driver.findElement(By.id(prop.getProperty("OnDemandDoctor"))).click();

		// Handle New Tab Window
		Set<String> windowIds = driver.getWindowHandles();
		Iterator<String> itr = windowIds.iterator();

		String appointmentPageID = itr.next();
		String bookAppointmentPageId = itr.next();

		driver.switchTo().window(bookAppointmentPageId);

		// Verify Appointment Page 
		Assert.assertEquals(driver.findElements(By.xpath(prop.getProperty("doctorverification_xpath"))),
				prop.getProperty("OnDemandDoctor"));
		
		// Select Appointment Date 
		selectAppointmentDate();
		
		// Go to Appointment 
		driver.findElement(By.id(prop.getProperty("gotoAppointment_id"))).click();
		driver.findElement(By.xpath(prop.getProperty("cancelPopUp_xpath"))).click();
		
		// Enter Mobile Details 
		driver.findElement(By.xpath(prop.getProperty("mobileNumber_xpath"))).sendKeys("7028740285");
		driver.findElement(By.xpath(prop.getProperty("continueBtn_xpath"))).click();
		
		 
		selectValueFromDropDown(driver.findElement(By.id("titleDropdown_id")),prop.getProperty("nameTitle"));
		driver.findElement(By.id(prop.getProperty("firstName"))).sendKeys(prop.getProperty("FirstName"));
		driver.findElement(By.id(prop.getProperty("lastName"))).sendKeys(prop.getProperty("LastName"));
		
		// Select DOB
		driver.findElement(By.id(prop.getProperty("dob_id"))).click();
		datePickerFromDropDownCalender(prop.getProperty("dob"));
		
		// validate Options in Gender
		WebElement genderDropDown = driver.findElement(By.id(prop.getProperty("gender_id2")));
		Select dropdown = new Select(genderDropDown);
		dropdown.getOptions();
		for (WebElement dropDownValue : dropdown.getOptions()) {
			System.out.println(dropDownValue.getText());
		}

		dropdown.selectByVisibleText("Male");
		
		// Select State
		selectFromDropDown(driver.findElement(By.id("state_id")) ,prop.getProperty("StateName"));
		
		// Select City 
		selectFromDropDown(driver.findElement(By.id("city_id")),prop.getProperty("CityName"));
		
	}
}
