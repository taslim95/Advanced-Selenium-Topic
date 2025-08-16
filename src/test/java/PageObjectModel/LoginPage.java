package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
/*
 * Object Repository for sauceDEmo WebPAge
 */
public class LoginPage {
	WebDriver driver;
	//Create A Constructor
	LoginPage(WebDriver d)
	{
		driver=d;//intializing The Constructor here
	}
//find webELelmets--- without using PageFactory MOdelhere
	//locate WebElements
	By username =By.id("user-name");//for username
	By password =By.id("password");//for password
	By login =By.id("login-button");//for LOginBTn
	//create a method-- for each WebELements
	public void enterUsername(String uname)
	{
		driver.findElement(username).sendKeys(uname);
	}
	public void enterPassword(String pwd)
	{
		driver.findElement(password).sendKeys(pwd);
	}
	public void clickOnLoginBtn()
	{
		driver.findElement(login).click();
	}

}
