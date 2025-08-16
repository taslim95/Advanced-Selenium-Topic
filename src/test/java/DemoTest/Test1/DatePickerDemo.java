package DemoTest.Test1;

import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickerDemo {
	public static void main(String[] args) throws InterruptedException {
		//31-Dec-2024
		String expectedDay="8";
		String expectedMonth="July";
		String expectedYear="2022";


		//launch browser
		System.setProperty("Webdriver.chrome.driver", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		//maximi2ze Browser.
		driver.manage().window().maximize();
		//open url
		driver.get("https://jqueryui.com/datepicker/");
		//switch to iframe
		driver.switchTo().frame(0);//we switched here inside the frame beacuse it's in the frame
		//find date picker webelement to perform click action
		WebElement datepicker=driver.findElement(By.id("datepicker"));
		datepicker.click();//to perform click operation
		//now select the expected date from calender
		/*
		 * //span[@class="ui-datepicker-month"]
		 * //span[@class="ui-datepicker-year"]
		 */
		while (true)
		{
			String calenderMonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String calenderYear=driver.findElement(By.xpath("//span[@class=/'ui-datepicker-year/']")).getText();
			if (calenderMonth.equals(expectedMonth)&& calenderYear.equals(calenderYear))

			{
				List<WebElement> daysList = driver.findElements(By.xpath("//table//tbody//tr//td"));
				for(WebElement e:daysList)
				{
					String calenderDay= e.getText(); 
					if (calenderDay.equals(expectedDay))
					{
						e.click() ;
						break;
					}
				}
				break;
			}
			else {
				driver.findElement(By.xpath("//span[@class='ui-icon-circle-triangle-e']")).click();
				{

				}
			}
		}

		//Thread.sleep(5000);
	}
}
