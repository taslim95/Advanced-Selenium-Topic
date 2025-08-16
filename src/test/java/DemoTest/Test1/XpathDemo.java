package DemoTest.Test1; 

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathDemo {

	public static void main(String[] args) {
		//launch chrome browser
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		//open swg lab page
		driver.get("http://www.saucedemo.com");
		//locate userName using single attribute
		//driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
		//locate userName using contains
		//driver.findElement(By.xpath("//input[contains(@id,'user')]")).sendKeys("standard_user");
		//locate userName using starts with
		//driver.findElement(By.xpath("//input[starts-with(@name,'user')]")).sendKeys("standard_user");
		//locate userName using text locator
		driver.findElement(By.xpath("//input[starts-with(@name,'user')]")).sendKeys("standard_user");

		//locate password using multiple attribute
		driver.findElement(By.xpath("//*[@id='password'][@name='password']")).sendKeys("secret_sauce");
		//locate login button---using single attribute
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		//switch to product page
		String currentWindowHandle=driver.getWindowHandle();
		driver.switchTo().window(currentWindowHandle);
		driver.findElement(By.xpath("//button[@id='add-to-cart-sauce-labs-backpack' and @name='add-to-cart-sauce-labs-backpack']")).click();
		driver.findElement(By.xpath("//button[@id='add-to-cart-sauce-labs-bike-light' and @name='add-to-cart-sauce-labs-bike-light']")).click();
		driver.close();
	}

}
