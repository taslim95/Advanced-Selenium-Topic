package DemoTest.Test1;
import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class fluentWaitExample {
	/*
	 * Fluent Wait--is a coustom wait for particular webElement
	 * here we can handle the exception without using try catch block
	 * can also display a coustom message to the end user
	 * polling time can be specified by the user for each and every web element
	 */
	public static void main(String[] args) {
		//launch Browser
		System.setProperty("webDriver.chrome.exe", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		//maximize browser
		driver.manage().window().maximize();
		//open Url
		driver.get("http://www.ebay.in/seller-center/");
		//FluentWait for 10 seconds
		Wait <WebDriver> wait =new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(10))//1.Timeout method is used for wait time duration here
				.pollingEvery(Duration.ofSeconds(2))//2..polling method is used for polling time here
				.withMessage("This Is Coustom Message")//2.1..we can also add coustom message in Fluent Wait
				.ignoring(NoSuchElementException.class);//3..ignoring method is used to ignore exception if occurs here
		// * Adding Fluent Wait(Coustom wait here with poll  wait time here just before the find element */
		WebElement element=	wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("START SELLING")));
		element.click();
//		Stopwatch watch=null;//Using stopwatch here --- we are using stop watch here to count the seconds-------1.1
		//find webelement  "START SELLING"
//		try {
//			watch=Stopwatch.createStarted();//stop watch started here ----1.2
//			WebElement element=	wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("START SELLING")));
//			element.click();
//			driver.findElement(By.linkText("START SELLING")).click();
//		}
//		catch(Exception e)
//		{
//			watch.stop();//Stop watch stopped here
//			System.out.println("waiting time as per Stopwatch in sec ... -"+watch.elapsed(TimeUnit.SECONDS) + "Seconds");//shows the amount of time for the implicit wait
//			System.out.println("Exception  occured and handled ---- web element not found over here ");
//		}

	}
	

}
