package DemoTest.Test1;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AutoITFileUpload {

	public static void main(String[] args) {
		//launch chrome browser
				System.setProperty("webdriver.chrome.driver",  "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
				WebDriver driver=new ChromeDriver();
				//maximize browser
				driver.manage().window().maximize();
				//open url
				driver.get("https://the-internet.herokuapp.com/upload");
				//locate element--find Choose file web element---using Actions Class
				WebElement button=driver.findElement(By.id("file-upload"));
				Actions act=new Actions(driver);
				act.moveToElement(button).click().perform();
				//integrate the Exe Autofile that you have created using AutoIT Script Editor
				try {
					Runtime.getRuntime().exec("C://Users//Hp//Desktop//fileUpload2K24.exe" +" "+"C:\\Users\\Hp\\Desktop\\introduction sample.txt");
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}  //replace the Double // in the path				
	}

}
