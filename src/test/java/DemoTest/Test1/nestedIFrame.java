package DemoTest.Test1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class nestedIFrame {
	/*
	 * to access element inside  i frame we need to 
	 * 1.switch to that particular web element
	 * 2.by using 3 methods we can locate to iframes
	 *    i.e ..1>by id 
	 *           2>by name
	 *           3>by frame index
	 */
		public static void main(String[] args) {
			//open chrome browser
			System.setProperty("webdriver.chrome.driver", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
			WebDriver driver=new ChromeDriver();
			//maximize browser
			driver.manage().window().maximize();
			//open url
			driver.get("https://chercher.tech/java/nested-frames-selenium-webdriver");
			//switch to parent  frame or frame
			WebElement iframeElement = driver. findElement(By.name("packageListFrame"));
			driver. switchTo().frame("frame1");//parent frame/outer frame
			driver. switchTo().frame("frame3");//child frame/inner frame

			//find web element
			driver.findElement(By.tagName("input")).sendKeys("this is text msg:");
			//switch to default content/main page
			driver.switchTo().defaultContent();//main page
			driver.switchTo().frame("frame2");
			//find web element "Alert" Link text of 2nd frame
			WebElement dropDownElement=driver. findElement (By.id("animals"));
			Select dropDown= new Select (dropDownElement);
			dropDown.selectByVisibleText("Avatar");
			//switch to main page
			driver.switchTo().defaultContent();//main page
			
		}
	
	
}
