package TestNG.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//used * here to import all the associated files in single statement
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DataProviderWithDataProvider { 
	//Setup Method....1st Step
	//open Browswer
	WebDriver driver;//browser declare Globally
	@BeforeMethod //to call setup method before each and every Method execution
	public void Setup()//to launch Chrome browser
	{
		WebDriverManager.chromedriver().setup();//
		driver=new ChromeDriver();   //intantiate or allocate memory to web Driver
		//open url
		driver.get("http://www.google.com");
		//maximize Browser
		driver.manage().window().maximize();
	}
	@AfterMethod //to call tearDown method after each and every Method execution
	public void tearDown()//to close browser
	{
		driver.quit();
	}
	@Test (dataProvider ="searchDataProvider")
	public void searchKeyWord(String keyword)
	{
		WebElement searchBox= driver.findElement(By.name("q"));
		searchBox.sendKeys(keyword);
		searchBox.sendKeys(Keys.ENTER);//to click enter
	}
	@DataProvider (name = "searchDataProvider")
	public Object [][] searchDataProviderMethod() //data provider always returns "two Dimensional OBJECT Array"
	{
		Object [][] searchData = new Object[2][1];//2 row and 1 column
		searchData [0][0]= "Taj Mahal"; //row =1, col=1 
		searchData [1][0]= "India gate"; //row =2, col=1 
		return searchData;// return statement is Compulsory to return the data provided

	}

}
