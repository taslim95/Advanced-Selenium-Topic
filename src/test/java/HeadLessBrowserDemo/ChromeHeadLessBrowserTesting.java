package HeadLessBrowserDemo;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.*;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;
/*
 * Headless Browser doesn't have GUI.
 */
public class ChromeHeadLessBrowserTesting {
	public static void main(String[] args) {
		//launch ChromeBrowser
		WebDriverManager.chromedriver().setup();
		//headless Browser setting
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--headless");
		//options.setHeadless(true);
		WebDriver driver=new ChromeDriver(options);

		//open url
		driver.get("https://www.google.com");
		//print title of WebPage
		System.out.println("Before Search Title : "+driver.getTitle());
		//find searchBox web element
		WebElement searchBox=driver.findElement(By.name("q"));
		//search with desired KeyWord
		searchBox.sendKeys("Banglore");
		searchBox.sendKeys(Keys.ENTER);
		System.out.println("After Search Title : "+driver.getTitle());

		//add sleep of few seconds
		try {
			Thread.sleep(300);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.quit();
	}

}
