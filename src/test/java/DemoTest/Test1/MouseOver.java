package DemoTest.Test1;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOver {

	public static void main(String[] args) throws InterruptedException {
		//launch browser
				System.setProperty("webdriver.chrome.driver", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
				WebDriver driver=new ChromeDriver();
				//maximize chrome Browser
				driver.manage().window().maximize();
				//wait 10 seconds
				driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
				//open web page-https://www.ebay.com/sellercenter
				driver.get("https://www.ebay.com/sellercenter");
				WebElement element=driver.findElement(By.linkText("Shipping"));
				/*creating instance of actions class to perform MouseOver action
				 */
				Actions act=new Actions(driver);
				act.moveToElement(element).perform();//moveToElement() for mouse over action
				Thread.sleep(10000);
				driver.close();
				System.out.println("browser closed");
	}

}
