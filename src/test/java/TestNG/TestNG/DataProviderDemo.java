package TestNG.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DataProviderDemo {
	
	@Test (dataProvider="searchDataSet", dataProviderClass =DataProviderMethod.class)
	public void TestCaseGoogleSearch(String Country, String Monument ) {
		//launch Chrome Browser
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		//open url
		driver.get("https://www.google.com");
		WebElement searchBox= driver.findElement(By.name("q"));
		//enter the combination of Country and Monument
		searchBox.sendKeys(Country +" "+Monument);
		driver.findElement(By.name("btnK")).submit();
		
			}

}
