package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_using_AndExpression {
	public static void main(String[] args) {
		System.setProperty("WebDriver.chrome.driver","C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe"); //
		WebDriver driver = new ChromeDriver(); //
		//to maximize the window
		driver.manage().window().maximize();
		driver.navigate().to("https://www.saucedemo.com/");
		//locate username BY USING SINGLE Attribute
		driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
		//locate password by using multiple attribute
		driver.findElement(By.xpath("//*[@id='password'][@name='password']")).sendKeys("secret_sauce");
		//loacte login button 
		driver.findElement(By.xpath("//input[@class='submit-button btn_action']")).click();
		//driver.close();
	}

}
