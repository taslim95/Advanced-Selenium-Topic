package DemoTest.Test1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class datePickerDemo2 {

	public static void main(String[] args) {
		//8-July-2022
		String expectedDay="8";
		String expectedMonthYear="July 2022";


		//launch browser
		System.setProperty("Webdriver.chrome.driver", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		//maximi2ze Browser.
		driver.manage().window().maximize();
		//open url
		driver.get("https://www.redbus.in/");
				//find date picker webelement to perform click action
		WebElement datepicker=driver.findElement(By.id("onward_cal"));//
		datepicker.click();//to perform click operation
		//now select the expected date from calender
		/*
		 * //span[@class="ui-datepicker-month"]
		 * //span[@class="ui-datepicker-year"]
		 */
		while (true)
		{
			String calenderMonthYear=driver.findElement(By.xpath("//td[@class ='monthTitle']")).getText();
			if (calenderMonthYear.equals(expectedMonthYear))
			{
				driver.findElement(By.xpath("//td[text()='" + expectedDay + "']")).click();
						break;
					}
				}
				break;
			}
			else 
			{
				driver.findElement(By.xpath("//td[@class='next']")).click();
				{

				}
			}
		}

		Thread.sleep(5000);
	}

}
