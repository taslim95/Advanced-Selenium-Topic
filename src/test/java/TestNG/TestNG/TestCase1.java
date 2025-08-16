package TestNG.TestNG;
import org.testng.annotations.*;

public class TestCase1 {
     @BeforeTest
	public void BeforeTest() {
		System.out.println("Before Test...........");
	}
     @AfterTest
 	public void AfterTest() {
 		System.out.println("After Test...........");
 	}
	@BeforeSuite
	public void BeforeCLass() {
		System.out.println("Before SUITE....");
	}
	@AfterSuite
	public void AfterCLass() {
		System.out.println("After SUITE....");
	}
	@BeforeClass
	public void BeforeClass() {
		System.out.println("Before class....");
	}
	@AfterClass
	public void AfterClass() {
		System.out.println("After CLass");
	}
	@BeforeMethod
	public void beforeMethod()
	{
		System.out.println("Before method.....");
	}
	@AfterMethod
	public void AfterMethod() {
		System.out.println("After Method............");
	}
	@Test
	public void test1() {
		System.out.println("This is Test 1");
	}
	@Test
	public void test2() {
		System.out.println("This is Test 2");

	}

}
