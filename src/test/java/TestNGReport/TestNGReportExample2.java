package TestNGReport;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestNGReportExample2 {
	@Test
public void googleSearch() {
	//launch Chrome Browser
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	Reporter.log("Chrome browser opened.....");
	//open Url
	driver.get("https://www.google.com");
	Reporter.log("Google Url opened.....");

	//locate search box
	WebElement searchBox=driver.findElement(By.name("q"));
	//enter keyword in searchBox
	searchBox.sendKeys("Taj Mahal");
	Reporter.log("Taj Mahal Keyword Entered.....");

	//press enter key
	searchBox.sendKeys(Keys.ENTER);
	Reporter.log("Enter key Pressed.....");

	//quit browser
	driver.quit();
	Reporter.log("Driver quit....or Browser closed......");

	
}
}
