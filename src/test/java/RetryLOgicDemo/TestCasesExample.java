package RetryLOgicDemo;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestCasesExample {
	@Test
public void TestCase01()
{
	Assert.assertTrue(false);//test Case will fail here delibertely bcz..of False Parameter
}
	@Test
public void TestCase02()
{
	Assert.assertTrue(false);//test Case will fail here delibertely bcz..of False Parameter
}
	@Test
public void TestCase03()
{
	Assert.assertTrue(true);//test Case will pAss here delibertely bcz..of False Parameter
}
}
