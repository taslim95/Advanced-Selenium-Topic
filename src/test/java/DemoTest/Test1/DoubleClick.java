package DemoTest.Test1;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick {

	public static void main(String[] args) {
		//launch browser
				System.setProperty("webdriver.chrome.driver", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
				WebDriver driver=new ChromeDriver();
				//maximize chrome Browser
				driver.manage().window().maximize();
				//wait 10 seconds
				driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
				//open web page---https://demoqa.com/buttons
				driver.get("https://demoqa.com/buttons");
				//LOCATE RIGHT CLICk
				WebElement button =driver.findElement(By.xpath("//button[@id='doubleClickBtn']"));//double click
				//to perform Right click mouse operation---
				//1step..we need to create an object of Actions CLass..
				Actions act=new Actions(driver);
				//2nd step.. use method contextClick and parameterised it with the object of web element on which you wants to perform operation
				//3rd Step.. then use the method build().perform().. r perform()...to click on the element
				//act.contextClick(button).perform();//or use the method buil().perform --both are correct
				act.doubleClick().build().perform();//Double click
				System.out.println("Script testing Done");
				driver.close();
				System.out.println("browser closed");
}
}
