package ExtentReportDemo;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class BasicExtentReportClass {
	/*
	 * //create 3 variables for extent Reports
	 *1.ExtentSparkReporter --create Object
	 *2.ExtentReports--create Object
	 *3.ExtentTest ---Create Object
	 */
	ExtentSparkReporter htmlReporter;
	ExtentReports reports;
	ExtentTest test;
	//now...initialize reports and Configure..
	//and Configure reports..
	@BeforeTest //executes before Test 
	public void startReport()
	{
		htmlReporter =new ExtentSparkReporter ("ExtentReportDemo.html");//create object
		reports=new ExtentReports();//initialize report
		reports.attachReporter(htmlReporter);//attach Reports

		//add environment details in test report
		reports.setSystemInfo("Machine","testpc1");
		reports.setSystemInfo("OS","Winodws 11");
		reports.setSystemInfo("user","prachi");
		reports.setSystemInfo("Browser","Chrome");

		//change Look and feel----look and Feel
		htmlReporter.config().setDocumentTitle("Extent Report Demo");
		htmlReporter.config().setReportName("Test Report");
		htmlReporter.config().setTheme(Theme.STANDARD);
		htmlReporter.config().setTimeStampFormat("EEEE,MMMM dd, yyyy,hh:mm a '('zzz')'");
	}
	@Test
	public void  LaunchBrowser() {
		//create Test
		test = reports.createTest("Launch Browser and open Url");
		Assert.assertTrue(true);//test passed
	}
	@Test
	public void  VerifyTitle()
	{
		//create Test
		test = reports.createTest("verify Title");
		Assert.assertTrue(false);//test failed
	}
	@Test
	public void  VerifyLogo()
	{
		//create Test
		test = reports.createTest("Verify Logo");
		Assert.assertTrue(true);//test passed
	}
	@Test
	public void  VerifyEmail()
	{
		//create Test
		test = reports.createTest("Verify Email");
		Assert.assertTrue(true);//test passed
		throw new SkipException("Skipping the test case with Exception");
	}
	@Test
	public void  VerifyUserName()
	{
		//create Test
		test = reports.createTest("Verify User Name");
		Assert.assertTrue(true);//test passed
	}
	@AfterMethod//executes after each and every Test method
	public void getTestResult(ITestResult result)
	{
		if(result.getStatus()==ITestResult.FAILURE) {
			test.log(Status.FAIL, MarkupHelper.createLabel(result.getName() +"Fail", ExtentColor.RED));//we will use extent test log status here
			test.fail(result.getThrowable());
		}
		else if(result.getStatus()==ITestResult.SUCCESS)
		{
			test.log(Status.FAIL, MarkupHelper.createLabel(result.getName() +"Pass", ExtentColor.GREEN));//we will use extent test log status here
		}
		else if(result.getStatus()==ITestResult.SKIP)
		{
			test.log(Status.SKIP, MarkupHelper.createLabel(result.getName() +"Skipped", ExtentColor.YELLOW));//we will use extent test log status here
		}
	}
	@AfterTest
	public void tearDown()
	{
		reports.flush();
	}

}
