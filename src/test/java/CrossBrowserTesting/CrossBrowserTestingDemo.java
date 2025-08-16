package CrossBrowserTesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.*;


import io.github.bonigarcia.wdm.WebDriverManager;

public class CrossBrowserTestingDemo {
	WebDriver driver;//1.Create Object Of WebBrowser

	//@BeforeMethod // 2.before executing ANyMethod we Use Before method to launch WebBrowser
	@BeforeMethod
	@Parameters("browser")//for assigning parameters to open Browser we Use Parameter @ here.. that we acces through 
	//XMl file ..to change The Browser config... during Testing..
	public void launchBrowser(String browser)
	{
		switch(browser.toLowerCase())
		{
		case "chrome" :
		
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();//for ChromeBrowser
		break;
		case "msedge":
			WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();//for Edge Browser
			break;
		case "firefox":
			WebDriverManager.firefoxdriver().setup();
			driver=new FirefoxDriver();//for Edge Browser
			break;
		default:
			driver=null;//when we don't have any Browser..
		//we use Null
			break;
		}
	}
	@Test
	public void VerifyTitle()
	{
		//open Url
		driver.get("http://www.google.com");
		String expectedTitle ="Google";//create String Variable of Expected Title
		String actualTitle =driver.getTitle();
		Assert.assertEquals(actualTitle, expectedTitle);//we are Using Assert CLass here to verify the title of the web PAge 

	}
	@AfterMethod
	public void Quit() {
		driver.quit();
	}
}

