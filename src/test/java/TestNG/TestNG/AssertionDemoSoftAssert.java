package TestNG.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AssertionDemoSoftAssert {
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
			//Create an Object of Soft Assert Class
			SoftAssert SoftVerify=new SoftAssert();
			//Verify Title of the WebPAge
			System.out.println("Verifying title of the Web Page.....................................");
			//class="wikipedia-icon"
			String expectedTitle="Automation Testing Practice-----FAiled"; //Delibretely failing the Script ob inserting Wrong Expected message..
			String actualTitle=driver.getTitle();
			SoftVerify.assertEquals(expectedTitle, actualTitle,"Title Verified");
			//verify Wikipedia Icon
			System.out.println("Verifying presence of Wikipedia Icon");
			WebElement icon=driver.findElement(By.className("wikipedia-icon"));
			SoftVerify.assertTrue(icon.isDisplayed());
			//verify presence of  wikipedia Search Button
			System.out.println("Verifying presence of Wikipedia----- wikipedia-search Button");
			WebElement searchBtn= driver.findElement(By.className("wikipedia-search-input"));
			SoftVerify.assertTrue(searchBtn.isDisplayed());
			Thread.sleep(5000);
			driver.close();
			//report all failure message
			SoftVerify.assertAll();//it's mandatory to use this to get the info of failed message ...if not used it will not show failed methods

		}
	}
}
