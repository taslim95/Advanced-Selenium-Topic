package DemoTest.Test1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators_02 {
	public static void main(String[] args) {
		System.setProperty("WebDriver.chrome.driver","C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		//to maximize the window
		driver.manage().window().maximize();
		driver.navigate().to("https://www.saucedemo.com/");
		// locate username
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		System.out.println("user credentials Entered");
		//Locate Password
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		System.out.println("user credentials password Entered");
		//click login button
		driver.findElement(By.id("login-button")).click();
		System.out.println("Login done successfully");
		//to get current window handle
		String CurrentWindowHandle =driver.getWindowHandle();
		System.out.println("current window handle is -- "+CurrentWindowHandle);
		//to switch the window
		driver.switchTo().window(CurrentWindowHandle);
		//locate sauce labs bolt tshirt
		//driver.findElement(By.linkText("Sauce Labs Bolt T-Shirt")).click();//perform click operation by using click method
		System.out.println("-----------------------");
		//System.out.println("item selected");
		/*by using partial link text*/
		//driver.findElement(By.partialLinkText("Bolt T-Shirt")).click();//perform click operation by using click method
		//System.out.println("item selected by using partial link text locator");
		/*by using Find elements--- it returns list of web elements*/
		List <WebElement> elementList=driver.findElements(By.partialLinkText("Sauce"));
		//to know the size or list of element we use elementList.size() ----method
		System.out.println("the element size  "+elementList.size());
		//output--the element size  5
		

		
		
		// close the browser
		driver.quit();

	}

}
