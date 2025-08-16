package DemoTest.Test1;
/*
 * Important for Interview
 */
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CountHyperlinks {
	public static void main(String[] args) {
		//launch browser
			System.setProperty("webdriver.chrome.driver", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			//open web page---https://www.calculator.net/
			driver.get("https://www.calculator.net/");
			List <WebElement> linkElements=driver.findElements(By.tagName("a"));//here we will be using tag name...bcz list is created by using anchor tag..
               System.out.println("Total links on WebPage :- "+ linkElements.size());//to print the size of the total links
               for(WebElement el:linkElements) {
            	   System.out.println(el.getText());//to print text of all links 
               }
	driver.close();
	}
}