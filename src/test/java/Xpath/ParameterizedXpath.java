package Xpath;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ParameterizedXpath {

	public static void main(String[] args) throws InterruptedException {
		
		String month="August 2025";
		String date="25";
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://www.makemytrip.com/");
		Thread.sleep(2000);

		driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//label[@for='departure']")).click();
		Thread.sleep(2000);
		WebElement monthAndYear=driver.findElement(By.xpath("//div[@class='DayPicker-Caption']/div"));
		int flag=0;
		while(flag==0)
		{
			if(monthAndYear.getText().equals(month)) {
				flag=1;
			}
			else
			{
				driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
				Thread.sleep(1000);
			}
		}
		driver.findElement(By.xpath("//div[text()='"+month+"']/../following-sibling::div[@class='DayPicker-Body']//p[text()='"+date+"']")).click();

	}

}
