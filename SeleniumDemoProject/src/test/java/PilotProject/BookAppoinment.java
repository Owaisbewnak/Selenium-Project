package PilotProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BookAppoinment extends TestBaseClass {

	@Test
	public void bookAppoinmentTest() {

		// Read Data and Locator from property file
		driver.get(prop.getProperty("url"));
		waitforWebPageToLoad();

		// Open the Consultation Pop-up
		driver.findElement(By.linkText(prop.getProperty("doctor_name"))).click();
		waitforWebPageToLoad();
		driver.findElement(By.xpath(prop.getProperty("Consultation_btn"))).click();

		// Valid presence and visibility of Name and other filed
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(2));
		wait.until(ExpectedConditions.presenceOfElementLocated(By.id(prop.getProperty("name_id"))));
		wait.until(ExpectedConditions.elementToBeClickable(By.id(prop.getProperty("email_id"))));

		// Enter Name,Email,Mobile
		driver.findElement(By.id(prop.getProperty("name_id"))).sendKeys(prop.getProperty("patient_name"));
		driver.findElement(By.id(prop.getProperty("email_id"))).sendKeys(prop.getProperty("patient_email"));
		driver.findElement(By.id(prop.getProperty("mobile_id"))).sendKeys(prop.getProperty("patient_mobile"));

		// validate the text Below the date field
		WebElement dataText = driver.findElement(By.xpath(prop.getProperty("dateText_xpath")));
		Assert.assertEquals(dataText.getText(),
				"Preferred Date and Time is subject to change. Our support team will be in contact with you within 24 hours.");

		// validate Options in Gender
		WebElement genderDropDown = driver.findElement(By.id(prop.getProperty("gender_id")));
		Select dropdown = new Select(genderDropDown);
		dropdown.getOptions();
		for (WebElement dropDownValue : dropdown.getOptions()) {
			System.out.println(dropDownValue.getText());
		}

		dropdown.selectByVisibleText("Male");

		// Enter BirthDate 12/12/2005
		datePickerFromDropDownCalender(prop.getProperty("dob"));

		// Validate the Presence and visibility of prefered visiting Field 1
		wait.until(ExpectedConditions.presenceOfElementLocated(By.id(prop.getProperty("calenderPreferedDate1_id"))));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(prop.getProperty("calenderPreferedDate1_id"))));

		// Select Preferd visitng date Tomorrow
		datePickerFromSlidingCalender(prop.getProperty("appointment1_date"));
		
		// Validate the presence and visibility of preferred visiting field 2
		// Select preferred visiting date - Tomorrow
		
		// Verify the visibility of UHID 
		Assert.assertFalse(driver.findElement(By.id(prop.getProperty("uhid_id"))).isDisplayed());
		
		// Check Yes Radio Button 
		driver.findElement(By.id(prop.getProperty("radioBtnYes_id"))).click();
		Assert.assertTrue(driver.findElement(By.id(prop.getProperty("uhid_id"))).isDisplayed());
		
		// Enter UHID
		driver.findElement(By.id(prop.getProperty("uhid_id"))).sendKeys(prop.getProperty("UHID"));
		
		// Click No Radio Button 
		driver.findElement(By.id(prop.getProperty("radioBtnNo_id"))).click();
		Assert.assertFalse(driver.findElement(By.id(prop.getProperty("uhid_id"))).isDisplayed());
		
		// Click Yes, Verify UHID Field and Compare the Existing UHID 
		driver.findElement(By.id(prop.getProperty("radioBtnYes_id"))).click();
		Assert.assertTrue(driver.findElement(By.id(prop.getProperty("uhid_id"))).isDisplayed());
		String actualUHID = driver.findElement(By.id(prop.getProperty("uhid_id"))).getAttribute("value");
		String expectedUHID = prop.getProperty("UHID");
		Assert.assertEquals(actualUHID, expectedUHID);
		
		
		
	}

}
