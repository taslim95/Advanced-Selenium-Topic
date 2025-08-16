package ExtentReportDemo;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentListener implements ITestListener {
	/*
	 * TO generate Extent reports we ned to follow these steps
	 */
	ExtentSparkReporter htmlReporter;//create Object OF ExtentSparkReporter
	ExtentReports reports;//create Object OF ExtentReports 
	ExtentTest test;//create reports of ExtentTest

	public void configureReport() //Configure Method Should ve called before starting of the Test Execution
	//need to invoke on start of ONstart() 
	{
		htmlReporter =new 	ExtentSparkReporter("ExtentListenerReportDemo.html");//initialisation
		reports = new ExtentReports(); ///initialization
		reports.attachReporter(htmlReporter);
		//add system info or environment info
		reports.setSystemInfo("Machine", "TestPC01");
		reports.setSystemInfo("OS", "Windows 11");
		reports.setSystemInfo("Browser", "chrome");
		reports.setSystemInfo("User Name", "Taslim");
		//Configuration to change Look and Feel of report
		htmlReporter.config().setDocumentTitle("Extent Listener Report Demmo");
		htmlReporter.config().setReportName("This is my First Report");
		htmlReporter.config().setTheme(Theme.DARK);
	}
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
	test=	reports.createTest(result.getName());//
	test.log(Status.FAIL, MarkupHelper.createLabel("name of the failed Test case is : "+ result.getName(), ExtentColor.RED));//log 
	test.log(Status.PASS, MarkupHelper.createLabel("name of the Pass Test case is : "+ result.getName(), ExtentColor.GREEN));//log 
	test.log(Status.SKIP, MarkupHelper.createLabel("name of the Skip Test case is : "+ result.getName(), ExtentColor.YELLOW));//log 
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
		
		configureReport();//configure method invoked here
		System.out.println("On Start method invoked...........");	
	}
	@Override
	public void onFinish(ITestContext context) {
		System.out.println("On Finish method invoked...........");	
		reports.flush();//important to write //mandatory Method to generate  logs ..without this status log message will not be generated
	}

}
