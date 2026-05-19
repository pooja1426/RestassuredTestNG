package commonmethods;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class TestRetryAnalyzer implements IRetryAnalyzer {
	
	int start = 0;
	int stop = 5;

	public boolean retry(ITestResult result) {
		System.out.println(result);
		if (start < stop) {
			String testName = result.getTestName();
			System.out.println(testName + " failed in current iteration " + start + " , hence retrying for iteration : " + (start+1));
			start++;
			return true;
		}
		return false;
	}
}
