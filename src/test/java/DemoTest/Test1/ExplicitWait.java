package DemoTest.Test1;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.base.Stopwatch;
/*EXplicit WAit--- is web Elemenent Specific  with Expected conditions
 * Explicit wait -----is use for particular element not for all the WebELements on the Web Page...
 * as per the given Expected condition EXplicit Wait works...
 * 
 */
public class ExplicitWait {

	public static void main(String[] args) {
		//launch Browser
		System.setProperty("webDriver.chrome.exe", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		//maximize browser
		driver.manage().window().maximize();
		//open Url
		driver.get("http://www.ebay.in/seller-center/");
		//explicitWait for 10 seconds
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		// * Adding Explicit (with expected condition  wait  here just before the find element */
		Stopwatch watch=null;//Using stopwatch here --- we are using stop watch here to count the seconds-------1.1
		//find webelement  "START SELLING"
		try {
			watch=Stopwatch.createStarted();//stop watch started here ----1.2
			WebElement element=	wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("START SELLING")));
			element.click();
			driver.findElement(By.linkText("START SELLING")).click();
		}
		catch(Exception e)
		{
			watch.stop();//Stop watch stopped here
			System.out.println("waiting time as per Stopwatch in sec ... -"+watch.elapsed(TimeUnit.SECONDS) + "Seconds");//shows the amount of time for the implicit wait
			System.out.println("Exception  occured and handled ---- web element not found over here ");
		}

	}
}

