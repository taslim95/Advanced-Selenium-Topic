package TestNG.TestNG;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ReadDataFromExcelFile {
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
	public String [][] getExcelData(String fileName, String sheetName)
	{
		//declare array
		String [][] data=null;
		try {
			//Create object Of FileInput class
			FileInputStream inputStream =new FileInputStream (fileName);
			//Create XSSFWorkbook CLass Object for excel file manipulation
			XSSFWorkbook workBook=new XSSFWorkbook(inputStream);
			//now access the sheet in Workbook
			workBook.getSheet(sheetName);
			//get total number of rows count
			//1.create Object of XSSFSheet
			XSSFSheet excelSheet = workBook.getSheet(sheetName);
			//get total no. of rows.. we use  "getLastRowNum()" -method
			int ttlRows= excelSheet.getLastRowNum() +1;
			//get total no. of Cells -- ".getRow(0).getLastCellNum()"
			int ttlCells=excelSheet.getRow(0).getLastCellNum();
			//initialize array
			data=new String[ttlRows-1][ttlCells];
			//use loop
			for (int currentRow =1;currentRow <ttlRows; currentRow++)//for outer loop---Rows
			{
				for(int currentCell =0;currentCell<ttlCells;currentCell++)//for outer loop--Colums
				{
					data[currentRow - 1][currentCell] = excelSheet.getRow(currentRow).getCell(currentCell).getStringCellValue();

				//	data[currentRow-1][currentCell] =excelSheet.getRow(currentCell).getCell(currentCell).getStringCellValue();//print the value in String
				}
			}
			workBook.close();//close the Workbook it's mandatory
		} catch (Exception e) {
			e.printStackTrace();
		}
		return data;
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
		String fileName = "C:\\Users\\Hp\\Desktop\\searchData.xlsx";//stored file name in Variable
		Object [][] searchData =getExcelData(fileName,"Sheet1");//add sheet name here ..i.e Sheet1 here
		return searchData;// return statement is Compulsory to return the data provided
	}

}
