package DemoTest.Test1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;
/*
 * we have used single statement to perform login operation
 */
public class LoginForm {

	public static void main(String[] args) {
		// launch Browser
		WebDriverManager.chromedriver().setup();
		WebDriver d=new ChromeDriver();
		d.manage().window().fullscreen();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//open url
		d.get("https://www.saucedemo.com/");
		//		//enter Login details
		//		d.findElement(By.id("user-name")).sendKeys("standard_user");
		//		d.findElement(By.id("password")).sendKeys("secret_sauce");
		//		d.findElement(By.id("login-button")).click();
		//ANOTHER APPROACH----- By Using Actions Class we login here
		Actions act=new Actions(d);//pass the Object of WebDriver after creating Instance Of WebDriver
		Action seriesOfAction =act.moveToElement(d.findElement(By.id("user-name")))
				.click()
				.sendKeys("standard_user",Keys.TAB)
				.sendKeys("secret_sauce",Keys.ENTER).build();//we have used Build Method here at the end to build 
		//a confuguration in ACtion Class,,,..
		seriesOfAction.perform();//we have used Perform method here to perform operation by Using Action Class
		System.out.println("all actions Performed");
		d.close();
		System.out.println("Driver Closed");

	}

}
