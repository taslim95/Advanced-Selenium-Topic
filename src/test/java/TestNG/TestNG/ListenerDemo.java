package TestNG.TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
/*
 *Itest Listeners-- is used for Post Action Method based on the previous Actions
 */
//@Listeners (TestNG.TestNG.ListenerClass.class)

public class ListenerDemo {
	@Test
	public void login() {
		//launch Chrome Driver
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		//open Url
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		//enter login Credentials
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin",Keys.TAB,"admin123",Keys.TAB,Keys.ENTER);
		//verify webpage Title
		Assert.assertEquals(driver.getTitle(), "OrangeHRM");
	}
	@Test//failed this TestScript Purpose Fully
	public void testFail() {
		System.out.println("Failed Test Case");
		Assert.assertTrue(false);
	}
	@Test////Skipped this TestScript Purpose Fully
	public void testSkipped()
	{
		System.out.println("Skipped Test Case");
		throw new SkipException("Skipped Exception thrown...............");
	}
}
