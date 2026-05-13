package sit707_week5;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Date;

import org.junit.Assert;
import org.junit.Test;
import org.junit.BeforeClass;
import org.junit.AfterClass;

public class WeatherControllerTest {

	// Common variables for reuse across tests
	static WeatherController wController;
	static double[] temps;
	static int nHours;

	@BeforeClass
	public static void setUp() {
		// Initialise controller ONCE (Arrange)
		wController = WeatherController.getInstance();
		nHours = wController.getTotalHours();
		
		temps = new double[nHours];
		
		for (int i = 0; i < nHours; i++) {
			temps[i] = wController.getTemperatureForHour(i + 1);
		}
	}

	@AfterClass
	public static void tearDown() {
		// Shutdown controller ONCE
		wController.close();
	}

	@Test
	public void testStudentIdentity() {
		String studentId = "225159328";
		Assert.assertNotNull("Student ID is null", studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = "Vanshika Dhawan";
		Assert.assertNotNull("Student name is null", studentName);
	}

	@Test
	public void testTemperatureMin() {
		System.out.println("+++ testTemperatureMin +++");
		
		// Retrieve all the hours temperatures recorded as for today
		double minTemperature = 1000;
		for (double temperatureVal : temps) {
			if (minTemperature > temperatureVal) {
				minTemperature = temperatureVal;
			}
		}
		
		// Should be equal to the min value that is cached in the controller.
		Assert.assertTrue(wController.getTemperatureMinFromCache() == minTemperature);
	}

	@Test
	public void testTemperatureMax() {
		System.out.println("+++ testTemperatureMax +++");
		
		// Retrieve all the hours temperatures recorded as for today
		double maxTemperature = -1;
		for (double temperatureVal : temps) {
			if (maxTemperature < temperatureVal) {
				maxTemperature = temperatureVal;
			}
		}
		
		// Should be equal to the min value that is cached in the controller.
		Assert.assertTrue(wController.getTemperatureMaxFromCache() == maxTemperature);
	}

	@Test
	public void testTemperatureAverage() {
		System.out.println("+++ testTemperatureAverage +++");
		
		// Retrieve all the hours temperatures recorded as for today
		double sumTemp = 0;
		for (double temperatureVal : temps) {
			sumTemp += temperatureVal;
		}
		double averageTemp = sumTemp / nHours;
		
		// Should be equal to the min value that is cached in the controller.
		Assert.assertTrue(wController.getTemperatureAverageFromCache() == averageTemp);
	}
	
	@Test
	public void testTemperaturePersist() {
	    System.out.println("+++ testTemperaturePersist +++");

	    // Arrange
	    Date fixedDate = new Date(0);
	    WeatherController.setFixedDate(fixedDate);
	    String expectedTime = new SimpleDateFormat("H:m:s").format(fixedDate);

	    // Act
	    String persistTime = wController.persistTemperature(10, 19.5);

	    // Assert
	    Assert.assertEquals(expectedTime, persistTime);

	    WeatherController.clearFixedDate();
	}
}