package TestNG.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;
/*
 * difference between Hard Assert and Soft assert is mainly.... HardAssert instantly terminates the flow of The Program 
 * immediately on getting error it terminates the FLow Of the Program where as
 * Soft Assert does not terminates the flow of the Program on getting the Error during Execution flow
 * it collects all the error an print those error when the program execution is completely done.
 * --To use soft Assert we create an Object of Soft Assert class
 */
public class AssertionDemo {

	@Test 
	public void testMethod() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		//open Browser
		WebDriver driver=new ChromeDriver();
		//maximize window
		driver.manage().window().maximize();
		//open URL
		driver.get("https://testautomationpractice.blogspot.com");
				//Verify Title of the WebPAge
		System.out.println("Verifying title of the Web Page.....................................");
		//class="wikipedia-icon"
		String expectedTitle="Automation Testing Practice";
		String actualTitle=driver.getTitle();
		Assert.assertEquals(expectedTitle, actualTitle,"Title Verified");
		//verify Wikipedia Icon
		System.out.println("Verifying presence of Wikipedia Icon");
		WebElement icon=driver.findElement(By.className("wikipedia-icon"));
		Assert.assertTrue(icon.isDisplayed());
		//verify presence of  wikipedia Search Button
		System.out.println("Verifying presence of Wikipedia----- wikipedia-search Button");
		WebElement searchBtn= driver.findElement(By.className("wikipedia-search-input"));
		Assert.assertTrue(searchBtn.isDisplayed());
		Thread.sleep(5000);
		driver.close();
		//
	}
}
