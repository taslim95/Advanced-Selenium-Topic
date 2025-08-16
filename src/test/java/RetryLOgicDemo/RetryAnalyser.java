package RetryLOgicDemo;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
/*
 * IRetryAnalyzer-- is  an Unimplemented Method
 * which is used to retry failed test Cases
 */
public class RetryAnalyser implements IRetryAnalyzer {
//counter to keep track of failed retry attempts
	int counterForRetryAttempts =0;
	//set  maxm limit for retry
	int setMaxLimitForRetry =3;
	@Override
	//method To Retry Failed Test Cases
	public boolean retry(ITestResult result) {
		// TODO Auto-generated method stub
		return false;
	}
	
}
