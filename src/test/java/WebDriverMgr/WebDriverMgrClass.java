package WebDriverMgr;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebDriverMgrClass {
/*
 * Selenium WebDriver Manager Manages Automatically browsers by itself..
 * we don't need to maintain local browsers here...
 * we can easily run the test scripts on multiple Browsers over here...by using web Manager Class..
 */
	public static void main(String[] args) throws InterruptedException {
//launch different browsers ----by using WebDriverManager
		WebDriverManager.edgedriver().setup();
		WebDriver driver =new EdgeDriver();
		System.out.println("Driver launched......");

		driver.get("https://www.google.com/");
		Thread.sleep(5000);
		driver.close();
		System.out.println("Driver Closed......");
		
	}

}
