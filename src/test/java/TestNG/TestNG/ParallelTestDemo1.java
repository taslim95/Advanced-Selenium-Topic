package TestNG.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ParallelTestDemo1 {
	WebDriver driver;
	@Test
	public void verifyTitle() throws InterruptedException
	{
		//launch WebBrowser Chrome
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		//verify title
		Assert.assertEquals(driver.getTitle(),"Swag Labs");
		//close the Browser
		Thread.sleep(5000);//adding pause here Between the available 2 Methods --before Quit the Browser

		driver.quit();
	}
	@Test
	public void verifyLogo()
	{
		//launch WebBrowser Chrome
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		//verify logo
		WebElement logo= driver.findElement(By.xpath("//div[@class='login_logo']"));
		Assert.assertTrue(logo.isDisplayed());//verify using Assert & isDisplayed with the Assert CLass and is Dispalyed method
		//close the Browser
		driver.quit();

	}

}
