package DemoTest.Test1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators_SubStringMethod {
	public static void main(String[] args) {
		System.setProperty("WebDriver.chrome.driver", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		// to maximize the window
		driver.manage().window().maximize();
		driver.navigate().to("https://www.saucedemo.com/");
		// locate username BY USING ---tag#id
		driver.findElement(By.cssSelector("input#user-name")).sendKeys("standard_user");
		System.out.println("user credentials Entered");
		// Locate Password---BY using tag and attribute
		driver.findElement(By.cssSelector("input[name=password]")).sendKeys("secret_sauce");
		System.out.println("user credentials password Entered");
		// click login button----using tag.value of class name
		driver.findElement(By.cssSelector("input.submit-button")).click();
		// switch to product page
		String CurrentwindowHandle = driver.getWindowHandle();
		driver.switchTo().window(CurrentwindowHandle);
		// add to cart ---tag.valueClass[attribute=value]
		driver.findElement(By.cssSelector("button.btn[name=add-to-cart-sauce-labs-backpack]")).click();
		// click login button----using tag.value of class name
		System.out.println("Product added to cart");
		// tag[attribute$=substring]---for end with locator
		//driver.findElement(By.cssSelector("button[name$=light]")).click();//--- here we have Used $ sign which indicates the last word of the locator
		//System.out.println("2nd Product added to cart---check cart there will be 2 product in the cart");
		//driver.close();//driver Closed 
		driver.findElement(By.cssSelector("button[name*=light]")).click();//--- here we have Used * sign which indicates the complete word of the locatorin that u can select any word
		System.out.println("2nd Product added to cart---check cart there will be 2 product in the cart");
		driver.close();//driver Closed 
		System.out.println("browser closed check console window");

	}

}
