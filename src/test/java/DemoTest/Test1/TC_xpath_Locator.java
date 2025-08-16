package DemoTest.Test1;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_xpath_Locator {
//WebDriver driver;
	public static void main(String[] args) {
		System.setProperty("WebDriver.chrome.driver","C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://www.saucedemo.com/");
		System.out.println("web page open and accessible now");
		// locate username
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		System.out.println("user name Entered for login");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		System.out.println("user password Entered");
		driver.findElement(By.id("login-button")).click();
		System.out.println("Login done successfully");
		driver.close();
		// close the browser
		//driver.quit();

	}

}
