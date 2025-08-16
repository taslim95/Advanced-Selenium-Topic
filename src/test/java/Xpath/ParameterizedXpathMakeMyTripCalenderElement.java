package Xpath;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ParameterizedXpathMakeMyTripCalenderElement {

	public static void main(String[] args) throws InterruptedException {
		String month ="January 2025";
		String day ="11";
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.makemytrip.com/");
		System.out.println(driver.getTitle());
		driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();// close the Additional dialogueBox during Opening
		System.out.println("-----------------------------------------------------------");
		System.out.println("Additional dialogueBox Closed during Opening");
		System.out.println("-----------------------------------------------------------");
		driver.findElement(By.xpath("//label[@for='departure']")).click();//Locate The Departure WebElement
		System.out.println("-----------------------------------------------------------");
		System.out.println("Locate The Departure WebElement");
		System.out.println("-----------------------------------------------------------");
		Thread.sleep(10);
		WebElement monthAndYear = driver.findElement(By.xpath("//div[@class='DayPicker-Caption']/div"));	
		int flag=0;
		while (flag==0) {
			if(monthAndYear.getText().equals(month)) {
				flag=1;
			}
			else
			{
				driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();//Click on the next month proceed icon
				Thread.sleep(1000);
			}
		}
		driver.findElement(By.xpath("//div[text()='"+month+"']/../following-sibling::div[@class='DayPicker-Body']//p[text()='"+day+"']")).click();
		System.out.println("Program ends here");
		Thread.sleep(1000);
		driver.quit();
		System.out.println("----------------Browser Closed------------------------------");
	}

}
