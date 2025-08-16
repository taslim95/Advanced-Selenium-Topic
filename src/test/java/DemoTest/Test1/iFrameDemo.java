package DemoTest.Test1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class iFrameDemo {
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
		driver.get("https://www.rediff.com/");
		//switch to iframe moneyiframe
		driver.switchTo().frame("moneyiframe");
		//find web element & print value
		String nseindex=driver.findElement(By.id("nseindex")).getText();
		//print 
		System.out.println(nseindex);

	}
}
