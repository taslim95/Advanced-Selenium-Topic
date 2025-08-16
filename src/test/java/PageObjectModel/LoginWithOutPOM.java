package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginWithOutPOM {
public static void main(String[] args) {
	//launchChromeBrowser
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	//open Url
	driver.get("https://www.saucedemo.com/");
	//enter credentials
	driver.findElement(By.id("user-name")).sendKeys("standard_user");
	driver.findElement(By.id("password")).sendKeys("secret_sauce");
	driver.findElement(By.id("login-button")).click();
	
	
	
}

}
