package TestNG.TestNG;

import org.testng.ITestContext;
import org.testng.annotations.Test;
/*
 * Invocation count is used to run a Test Script Multiple Times Without Using Loop,,,
 */
public class InvocationCountDemo
{
	@Test(invocationCount=5)//we are Using Invocation cout here to run the Test Method Multiple Times ..here the 
	//count is 5.. so it will execute the same Multiple scripts  5 times
public void testMethod1(ITestContext context)
	{
		int currentInvocation=context.getAllTestMethods()[0].getCurrentInvocationCount();
		System.out.println("EXECUTING...... "+currentInvocation);

	System.out.println("Test Method 1...");
}
@Test(invocationCount=2)
	public void testMethod2(ITestContext context) {
	int currentInvocation=context.getAllTestMethods()[1].getCurrentInvocationCount();//change the index value if using this method in differnt method..here it is changed to 1
	System.out.println("EXECUTING...... "+currentInvocation);
		System.out.println("Test Method 2...");
	}
}
