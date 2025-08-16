package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage2_UsingPageFactory {
	//Using Page Factory here
	//Create Constructor
	WebDriver driver;
	LoginPage2_UsingPageFactory(WebDriver d)
	{
		/*Mandatory method
	1.Initialize Driver
	2..call PageFactory method
	*/
		driver =d;//1.intialize Driver
		//this method Will Create WebElements
		PageFactory.initElements(driver, this);//2.call Page Factory Init element Method
	}
	
	//identifying web Elements
	//identify Username
	@FindBy(id="user-name")//findElement method is not used in PageFactory Model
	WebElement username;//..for username
	//identify Username
		@FindBy(id="password")//findElement method is not used in PageFactory Model
		WebElement password;//..for password
		//identify Username
		@FindBy(id="login-button")//findElement method is not used in PageFactory Model
		WebElement loginBTn;////..for loginBtn
		//create a method-- for each WebELements
		public void enterUsername(String uname)
		{
			username.sendKeys(uname);
		}
		public void enterPassword(String pwd)
		{
			password.sendKeys(pwd);
		}
		public void clickOnLoginBtn()
		{
			loginBTn.click();
		}
}
