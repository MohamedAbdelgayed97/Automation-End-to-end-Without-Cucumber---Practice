package TestComponent;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/**
 * Retry analyzer for TestNG tests.
 * Automatically retries failed tests up to a specified number of times.
 * Can be used with @Test(retryAnalyzer = Retry.class) annotation.
 */
public class Retry implements IRetryAnalyzer {

	private int count = 0;
	private static final int MAX_RETRY = 1;

	/**
	 * Determines whether a failed test should be retried.
	 * 
	 * @param result The test result containing information about the test execution
	 * @return true if test should be retried, false otherwise
	 */
	@Override
	public boolean retry(ITestResult result) {
		if (count < MAX_RETRY) {
			count++;
			return true;
		}
		return false;
	}
}
