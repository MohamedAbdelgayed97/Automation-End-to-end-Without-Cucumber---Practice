package RahulshettyAccademyJavaCourse.resources;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

/**
 * Utility class for configuring and initializing Extent Reports.
 * Provides a centralized way to create and configure test reports.
 */
public class ExportReporterNG {

	/**
	 * Creates and configures an ExtentReports instance.
	 * Sets up the HTML report file path, report name, and system information.
	 * 
	 * @return Configured ExtentReports instance ready for test logging
	 */
	public static ExtentReports getReportObject() {
		String path = System.getProperty("user.dir") + "//reports//index.html";

		// Create the reports folder if it doesn't exist
		File reportsDir = new File(System.getProperty("user.dir") + "//reports");
		if (!reportsDir.exists()) {
			reportsDir.mkdirs();
		}

		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("Web Automation Results");
		reporter.config().setDocumentTitle("Test Results");

		ExtentReports extent = new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester", "Mohamed abdelgayed");
		return extent;
	}
}
