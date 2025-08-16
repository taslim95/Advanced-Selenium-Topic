package DemoTest.Test1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AuthenticationPopUp {

	public static void main(String[] args) {
		//launch chrome driver using WebDriver Manager
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		//open url
		driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
		driver.close();
		System.out.println("Authentication successfull & browser closed");
	}

}
