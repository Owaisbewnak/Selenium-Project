package PilotProject;


import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.annotations.Test;

public class TestHandsOn {

	@Test
	public void calenderTest() throws ParseException {
		
		/*
		 * Date Formats
		 * dd-MM-yyyy --- 11/04/2024
		 * dd-MMM-yyyy --- 11-Apr-2024
		 * dd-MMMM-yyyy --- 11-April-2024
		 */
	
		SimpleDateFormat datFormat = new SimpleDateFormat("dd-MM-yyyy");
		
		String dob = "19-10-2002";
		
		Date currentDate = new Date();
		Date suppliedDate = datFormat.parse(dob);
		
		if (currentDate.compareTo(suppliedDate)==1) {
			System.out.println(currentDate.compareTo(suppliedDate));
		} else {
			System.out.println(currentDate.compareTo(suppliedDate));
		}
		String currentD = datFormat.format(currentDate);
		System.out.println(currentD);
		
		// Extract the Day 
		String Day = new SimpleDateFormat("dd").format(currentDate);
		System.out.println("Current Day : " + Day);
		
		// Extract Month 
		String monthNumeric = new SimpleDateFormat("MM").format(currentDate);
		System.out.println("Current Month : " + monthNumeric);
		
		String monthA = new SimpleDateFormat("MMM").format(currentDate);
		System.out.println("Current Month : " + monthA);
		
		String monthB = new SimpleDateFormat("MMMM").format(currentDate);
		System.out.println("Current Month : " + monthB);
		
		// Extract Year 
		String year = new SimpleDateFormat("yyyy").format(currentDate);
		System.out.println("Current Year : " + year);
		
		
		
		
	}
}
