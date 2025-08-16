package TestNG.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ParallelTestDemo3 {
	WebDriver driver;
	@Test
	public void verifyTitle() throws InterruptedException
	{
		//launch WebBrowser Chrome
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		//locate ID field and pass the values
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		//locate PAssword field and pass the values
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		//login Button--click
		driver.findElement(By.id("login-button")).click();
		//verify title
		Assert.assertEquals(driver.getTitle(),"Swag Labs");
		//close the Browser
		Thread.sleep(5000);//adding pause here Between the available 2 Methods --before Quit the Browser
		driver.quit();
	
	}


}
