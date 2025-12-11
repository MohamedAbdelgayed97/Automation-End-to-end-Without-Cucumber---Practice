package TestComponent;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import RahulshettyAccademyJavaCourse.resources.ExportReporterNG;

/**
 * TestNG listener for generating Extent Reports.
 * Captures test execution events and creates detailed HTML reports with screenshots.
 */
public class Listeners extends BaseTest implements ITestListener {
	
	private ExtentTest test;
	private final ExtentReports extent = ExportReporterNG.getReportObject();
	private final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();

	/**
	 * Called when a test method starts execution.
	 * Creates a new test entry in the Extent report.
	 */
	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("Listener started: " + result.getMethod().getMethodName());
		test = extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test);
	}

	/**
	 * Called when a test method passes successfully.
	 * Logs a pass status in the Extent report.
	 */
	@Override
	public void onTestSuccess(ITestResult result) {
		extentTest.get().log(Status.PASS, "Test Pass");
	}

	/**
	 * Called when a test method fails.
	 * Logs failure details and attaches a screenshot to the Extent report.
	 */
	@Override
	public void onTestFailure(ITestResult result) {
		extentTest.get().fail(result.getThrowable());
		
		String filePath = null;
		
		// Retrieve driver instance from test class
		try {
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e1) {
			e1.printStackTrace();
		}

		// Capture screenshot and attach to report
		try {
			filePath = getScreenshot(result.getMethod().getMethodName(), driver);
			extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Called after all tests in a test suite have completed.
	 * Flushes the Extent report to ensure all data is written.
	 */
	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
	}

	@Override
	public boolean isEnabled() {
		return ITestListener.super.isEnabled();
	}
}
