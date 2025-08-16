package PropertiesFileDemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCaseExample {
	public static void main(String[] args) throws InterruptedException {

		//launch web Browser --chrome
		WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();
		//maximize Window
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//create Object Of config file
		ReadConfigFile configFile = new ReadConfigFile();

		//opne Url
		driver.get(configFile.getURL());
		//locate User name Text field and fill the details and login
		driver.findElement(By.name("username")).sendKeys(configFile.getUserName());
		//enter Password using properties File
		driver.findElement(By.name("password")).sendKeys(configFile.getPassword());
		//enter Login Button
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		System.out.println("Program ends");
		driver.close();
		Thread.sleep(2000);

		System.out.println("Driver Closed");
	}

}
