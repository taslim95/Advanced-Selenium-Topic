package DemoTest.Test1;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerticalScroll1 {
	public static void main(String[] args) {
		//launch chrome browser
		System.setProperty("webdriver.chrome.driver",  "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		//maximize browser
		driver.manage().window().maximize();
		//open url
		//driver.get("https://www.calculator.net/");//1st URL- for first 3 Js Methods
		driver.get("http://www.album.alexflueras.ro/");//2d url--for last HORIZONTAL METHOD

		//JavascriptExecutor js=(JavascriptExecutor) driver; //don't use new key word during type casting
		JavascriptExecutor js = (JavascriptExecutor)driver; //here we have type casted driver with JavascriptExecutor
		try{
			Thread.sleep(3000);
		}
		catch(InterruptedException e){
			e.printStackTrace();
		}
		//js.executeScript("window.scrollBy(0,500)");//--js.executeScript("window.scrollBy(x-pixels,y-pixels)")--
		//we will use this method to scroll as per the necessity to x and y axis--to move vertical we will use 
		//Y-axis---for vertical and X-Axis for horizontal in pixels
		//WebElement element=driver.findElement(By.linkText("BMI Calculator"));
		/*To Scroll down the web page by the visiblity  of the element
		 */
		//js.executeScript("argument[0].scrollIntoView();",element);
		/*
		 * To scroll down the webpage at the bottom of the page
		 */
	//	js.executeScript("window.scrollTo(0, document.body.scrollHeight");
		/*
		 * HOrizontal Scroll on the Web page
		 */
		WebElement element=driver.findElement(By.id("a7"));//1st step..find the web Element than use it JS method

		js.executeScript("argument[0].scrollIntoView();",element);


	}


}
 