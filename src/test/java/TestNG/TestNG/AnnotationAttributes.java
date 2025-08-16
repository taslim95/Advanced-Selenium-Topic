package TestNG.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AnnotationAttributes {
	@Test(priority =1)
	//@Test(description ="This is test 1")
public void TestCase1()
{
	System.out.println("Mobile Login Test Case......");
}
	@Test(dependsOnMethods= {"TestCase3"})
	//@Test(priority =2)
	//@Test(description ="This is test 2")
	//@Test(timeOut=200)//time out is used here for particularly this method only to avoid hinderance during the execution of other TestMethods
public void TestCase2()
{
//		try {
//			Thread.sleep(400);
//		} catch (InterruptedException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
	System.out.println("WeB Login Test Case......");
}
	@Test
	//@Test(priority =3)
	//@Test(description ="This is test 3")
public void TestCase3()
{
	System.out.println("API Login Test Case......");
	//Assert.assertTrue(false);
}
}
