package TestNG.TestNG;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.Listeners;
/*
 *Itest Listeners-- is used for Post Action Method based on the previous Actions
 */
public class ListenerClass implements ITestListener{
	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("Name Of test Started : "+result.getName());	
		//ITestListener.super.onTestStart(result);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("Name of test method Successfullly executed  : "+result.getName());	
		//ITestListener.super.onTestSuccess(result);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("Name Of test method Failed : "+result.getName());	
		//ITestListener.super.onTestFailure(result);
	}
	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("Name Of test method skipped : "+result.getName());	
		//ITestListener.super.onTestSkipped(result);
	}
	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		System.out.println("Name Of TestFailedButWithinSuccessPercentage : "+result.getName());	
		//.super.onTestFailedButWithinSuccessPercentage(result);
	}
	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		System.out.println("Name Of TestFailedWithTimeout : "+result.getName());	
		//ITestListener.super.onTestFailedWithTimeout(result);
	}
	@Override
	public void onStart(ITestContext context) {
		System.out.println("On Start method invoked...........");	
	}
	@Override
	public void onFinish(ITestContext context) {
		System.out.println("On Finish method invoked...........");	
	}

}
