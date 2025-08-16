package DemoTest.Test1;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImageLink {
	public static void main(String[] args) {
		//launch browser
				System.setProperty("webdriver.chrome.driver", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
				WebDriver driver=new ChromeDriver();
				//maximize chrome Browser
				driver.manage().window().maximize();
					//wait 10 seconds
				driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
				//open web page---https://www.opencart.com/index.php?roue=cms/demo
				driver.get("https://www.opencart.com/index.php?roue=cms/demo");
				//find web element image link open cart
				driver.findElement(By.xpath("//img[@title='OpenCart - Open Source Shopping Cart Solution']")).click();
				if(driver.getTitle().equals("OpenCart - Open Source Shopping Cart Solution")) {
					System.out.println("test passed");
				}
				else
					System.out.println("test failed");
				driver.close();
				System.out.println("----driver closed-----------");
				
	}

}
