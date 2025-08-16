package TestNG.TestNG;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class AutomobileClass {
	@Parameters({"AutomobileName"})
	@Test
	public void TestCase1(String name) 
	{
		System.out.println(name);
	}

}
