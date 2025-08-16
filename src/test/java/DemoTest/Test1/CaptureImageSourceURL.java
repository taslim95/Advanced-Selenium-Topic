package DemoTest.Test1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CaptureImageSourceURL {
	public static void main(String[] args) {
		//launch Browser
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		//open Url
		driver.get("https://www.facebook.com/");
		//maximize window
		driver.manage().window().maximize();
		//find faceBOOK image Web element
		WebElement imageLogo=driver.findElement(By.xpath("//img[@class='fb_logo _8ilh img']"));
		//capture "src" attribute Value of imageLogo
		System.out.println("source URL of image  --SRC Attribute value :  "+imageLogo.getAttribute("src"));
		driver.quit();
		System.out.println("browser closed");
	}

}
