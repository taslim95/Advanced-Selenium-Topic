package DemoTest.Test1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTable2 {

	public static void main(String[] args) {
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
		//Launch Browser
		WebDriver driver=new ChromeDriver();
		//maximize browser
		driver.manage().window().maximize();
		//open URL
		driver.get("https://testautomationpractice.blogspot.com/");
		//find total number of Rows using findElements and List of WebElements method..
		List<WebElement> rowList=driver.findElements(By.xpath("//table/tbody/tr"));
		System.out.println("number of Rows -- "+ rowList.size());
		//find total number of Columns using findElements and List of WebElements method..
		List<WebElement> columnList=driver.findElements(By.xpath("//table/tbody/tr[1]/th"));
		System.out.println("number of Column -- "+ columnList.size());
	}

}
