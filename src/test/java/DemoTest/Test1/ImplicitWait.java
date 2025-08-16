package DemoTest.Test1;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.base.Stopwatch;

public class ImplicitWait
{
/*
 * Implicit wait is a global wait--it applies to all web elements present  on the Web PAge ----it is not web element specific
 */
	public static void main(String[] args) {
//launch Browser
		System.setProperty("webDriver.chrome.exe", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		//maximize browser
		driver.manage().window().maximize();
		//open Url
		driver.get("http://www.ebay.in/seller-center/");
		/*IMplicitly wait is not for a particular wab element it works thnrough out the whole script commonly for every Elements
		 * Adding implicit wait  here just before the find element */
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//for 10 seconds --
		Stopwatch watch=null;//Using stopwatch here --- we are using stop watch here to count the seconds-------1.1
		//find webelement  "START SELLING"
		try {
			watch=Stopwatch.createStarted();//stop watch started here ----1.2
			driver.findElement(By.linkText("START SELLING")).click();
		}
		catch(Exception e)
		{
			watch.stop();//Stop watch stopped here
			System.out.println("waiting time i sec ... -"+watch.elapsed(TimeUnit.SECONDS) + "Seconds");//shows the amount of time for the implicit wait
			System.out.println("Exception  occured and handled ---- web element not found over here ");
		}
		
	}

}
