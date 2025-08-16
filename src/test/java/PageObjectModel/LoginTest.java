package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginTest {

	public static void main(String[] args) {
//launch Browser.
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		//Create Object of LOginPage
		LoginPage Pg=new LoginPage(driver);//passing WebDriver Arguments Here
		//open Url
		driver.get("https://www.saucedemo.com/");
		Pg.enterUsername("standard_user");
		Pg.enterPassword("secret_sauce");
		Pg.clickOnLoginBtn();
	}

}
