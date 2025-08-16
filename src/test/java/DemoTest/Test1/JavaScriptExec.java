package DemoTest.Test1;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExec {
	public static void main(String[] args) {
		//launch chrome Driver
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
		//Create Instance of Web driver with chrome Driver
		WebDriver driver=new ChromeDriver();
		//maximize browser
		driver.manage().window().maximize();
		//open URL
		driver.get("https://www.flipkart.com/");
		//create instance of JAva Script executor with loose coupling with web Driver
		JavascriptExecutor js= (JavascriptExecutor)driver;
		//enter text in search box
		js.executeScript("document.getElementById('Search_Data'). value='Aliya';");
		//click on find Button
		WebElement element=driver.findElement(By.xpath("//input[@value='Find']"));
		js.executeScript("arguments[0].click();",element);
//		//refresh Browser
//		js.executeScript("history.go(0)");
//		//get Domain name
//		String domain=	js.executeScript("return document.domain;").toString();
//		System.out.println("Domain : " + domain);
//		//get title
//		String title =js.executeScript("return document.title;").toString();
//		System.out.println("Title : " + title);
//		//get url name
//		String url =js.executeScript("return document.url;").toString();
//		System.out.println("url : " + url);
//		//draw border around web element
		js.executeScript("arguments[0].style.border ='3px solid red';", element);




	}

}
