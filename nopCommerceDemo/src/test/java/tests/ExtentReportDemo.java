package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportDemo {
	ExtentSparkReporter sparkReporter;
	WebDriver driver;
	ExtentReports extent;
	
	@BeforeTest
	public void setup() {
		sparkReporter = new ExtentSparkReporter("spark.html"); 
		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		driver = new ChromeDriver();	
	}
	@Test
	public void Test1() {
		ExtentTest test = extent.createTest("MyFirstTest","Sample description ");
		driver.get("https://www.google.com");
		test.pass("Navigated to Google");
		test.log(Status.INFO, "This step show usage of log(status,details");
		test.info("This step shows usage of info(details)");
		test.fail("details", MediaEntityBuilder.createScreenCaptureFromPath("screenshot.png").build());
		test.addScreenCaptureFromPath("screenshot.png");
		 
	}
	@Test
	public void Test2() {
		ExtentTest test = extent.createTest("MyFirstTest","Sample description ");
		driver.get("https://demo.nopcommerce.com/register");
		test.pass("Navigated to NopCommerce");
		test.log(Status.INFO, "This step show usage of log(status,details)");
		test.info("This step shows usage of info(details)");
		test.fail("details", MediaEntityBuilder.createScreenCaptureFromPath("screenshot.png").build());
		test.addScreenCaptureFromPath("screenshot.png");
		 
	}
	@AfterTest
	public void teardownTest() {
		driver.close();
		driver.quit();
		System.out.println("Test Complement");
	}
	
    @AfterSuite
	public void tearDown() {
		extent.flush();
	}
}
