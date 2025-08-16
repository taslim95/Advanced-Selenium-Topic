package DemoTest.Test1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestNGClass {
	@Test
	public void f() {

		{//launch ChromeBrowser
			WebDriverManager.chromedriver().setup();
			WebDriver driver=new ChromeDriver();
			driver.get("https://www.google.com/");
			String actualTitle=driver.getTitle();
			String ExpectedTitle="Google";
			System.out.println("Title Of the WEb page"+actualTitle);
			//to verify using Assert here
			Assert.assertEquals(actualTitle, ExpectedTitle);
			System.out.println("browser Closed");
			//close the browser

		}

	}
}
