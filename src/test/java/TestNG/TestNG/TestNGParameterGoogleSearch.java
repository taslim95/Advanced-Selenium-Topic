package TestNG.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestNGParameterGoogleSearch {
	@Parameters({"keyword"})
	@Test
public void googleSearch(String searchData) {
	//launch Browser
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();	
	//open URL
	driver.get("http//wwww.google.com");
	//open search box and search
	WebElement searchBox = driver.findElement(By.xpath("//textarea[@title='Search']"));
	searchBox.sendKeys(searchData);
	Assert.assertEquals(searchData, searchBox.getAttribute("Value"));
	driver.quit();
}
}
