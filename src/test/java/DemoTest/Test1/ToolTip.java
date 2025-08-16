package DemoTest.Test1;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToolTip {

	public static void main(String[] args) {
		//launch browser
				System.setProperty("webdriver.chrome.driver", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
				WebDriver driver=new ChromeDriver();
				//maximize chrome Browser
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
				//open web page-- https://www.facebook.com/
				driver.get("https://www.facebook.com/");
				//find sign up web element
				String actualToolTip=driver.findElement(By.xpath("//a[@href='/reg/']")).getAttribute("title");
				String expectedToolTip="Sign up for Facebook";
				if(actualToolTip.equals(expectedToolTip))
					System.out.println("Test Passed");
				else
					System.out.println("Test Failed");
					}

}
