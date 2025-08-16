package DemoTest.Test1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class iframeDemo2 {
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
			driver.get("https://www.selenium.dev/selenium/docs/api/java/index.html?overview");
			//switch to 1st frame
			WebElement iframeElement = driver. findElement(By.name("packageListFrame"));
			driver. switchTo().frame(iframeElement);
			//find web element
			driver. findElement(By.linkText("org. openqa.selenium")).click();
			//switch to main page
			driver.switchTo().defaultContent();//main page
			//swith to 2nd frame
			driver.switchTo().frame(1);
			//find web element "Alert" Link text of 2nd frame
			driver. findElement (By.linkText("Alert")).click();
			//switch to main page
			driver.switchTo().defaultContent();//main page
			//find & print total iframes on web page
			int noOfiframes =driver.findElements(By.tagName("iframe")).size();
			System.out.println("no of i frames: "+ noOfiframes);
		}
	
		
}
