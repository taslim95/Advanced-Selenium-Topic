package TestNG.TestNG;
import org.testng.annotations.Test;
import org.testng.annotations.*;
public class LoanDepartment {
	@Test
	public void MobileLoginPersonalLOan()
	{
		System.out.println("Mobile Login Personal Loan");
	}
	@Test //(enabled=false)
	public void WebLoginPersonalLOan()
	{
		System.out.println("Web Login Personal Loan");
	}
	@Test //(enabled=false)
	public void APILoginPersonalLOan()
	{
		System.out.println("Api Login Personal Loan");
	}
	@Test
	public void APILoginAutomobileLOan()
	{
		System.out.println("API Login Automobile Loan");
	}
	@Test
	public void WebLoginAutomobileLOan()
	{
		System.out.println("Web Login Automobile Loan");
	}
}
