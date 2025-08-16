package DemoTest.Test1;

import java.awt.AWTException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts {
	public static void main(String[] args) throws AWTException, InterruptedException {
		//launch browser
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		//maximize chrome Browser
		driver.manage().window().maximize();
		//wait 10 seconds
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		//open url
		driver.get("http://uitestpractice.com/Students/Switchto");
		//find alert button and perform click action
		//driver. findElement(By.xpath("//button[@id='alert']")).click();
		//find prompt button and perform click action
		driver. findElement(By.xpath("//button[@id='prompt']")).click();
		//switch to alert window, enter name
		driver.switchTo().alert().sendKeys("taslim");
		//accept alert
		driver.switchTo().alert().accept();//to ok alert
}
	}
