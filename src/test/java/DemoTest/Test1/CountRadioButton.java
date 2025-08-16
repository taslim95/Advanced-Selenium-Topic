package DemoTest.Test1;
/*
 * Count the Number of radio buttons on the webpage
 */
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CountRadioButton {

	public static void main(String[] args) {
		//launch browser
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		//maximize chrome Browser
		driver.manage().window().maximize();
			//wait 10 seconds
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		//open web page---https://udyamregistration.gov.in/Udyam_Login.aspx
		//driver.get("https://udyamregistration.gov.in/Udyam_Login.aspx");
		driver.get("https://www.calculator.net/");
		//find the list of all radio buttons using list of webElements
		List<WebElement> radioButton=driver.findElements(By.xpath("//input[@type='radio']"));
		System.out.println("Total number of Radio buttons on webpage : "+radioButton.size());//to print total number of Radio buttons on the webPage
		driver.close();//close the application
		
	}

}
