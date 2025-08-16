package DemoTest.Test1;
  
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_Locators {
	//WebDriver driver;
		public static void main(String[] args) {
			// System.setProperty("WebDriver.chrome.driver",
			// "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
			WebDriver driver = new ChromeDriver();
			driver.navigate().to("https://www.saucedemo.com/");
			// locate username
			driver.findElement(By.tagName("input")).sendKeys("standard_user");/*here we are using Locators as TagName 
			//by default it will return the first WebElement f multiple tag names having the same value..
			means it will return only the first element*/
			System.out.println("user credentials Entered");
			driver.findElement(By.tagName("input")).sendKeys("secret_sauce");/*
			here we can not identify the second web element by using the same TagName..eventually it will return the 
			web element which is associated with the first one..
			HENCE THE Script will fail here..
			*/
			System.out.println("user credentials password Entered");
			driver.findElement(By.id("login-button")).click();
			System.out.println("Login done successfully");
			// close the browser
			//driver.quit();

		}

}
