package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginTestFor_LoginPage2_PageFactoryModel {
	public static void main(String[] args) {
		//launch Browser.
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		//Create Object of LOginPage
		LoginPage2_UsingPageFactory  Pg=new LoginPage2_UsingPageFactory (driver);//passing WebDriver Arguments Here
		//open Url
		driver.get("https://www.saucedemo.com/");
		Pg.enterUsername("standard_user");
		Pg.enterPassword("secret_sauce");
		Pg.clickOnLoginBtn();
	}
}
