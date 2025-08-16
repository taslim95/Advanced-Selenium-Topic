package DemoTest.Test1;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenNewTabOrWindow {

	public static void main(String[] args) {
		//launch browser
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		//maximize chrome Browser
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		//open web page-- https://www.google.com/
		driver.get("https://www.google.com/");
		System.out.println("first page :-  "+driver.getTitle());//prints title of the current web page
	//open new tab
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.facebook.com/");
		System.out.println("Second page   :- "+ driver.getTitle());//https://www.facebook.com/
			//get window handles of open windows --returns set
		Set <String> windowHandles=driver.getWindowHandles();
		//save window handles in ArrayList
		List <String> handles=new ArrayList<String>();
		handles.addAll(windowHandles);
		driver.close();//latest tab has been closed but not the browser
		//to close the browser we need to switch it to tab 1 .. then close
		driver.switchTo().window(handles.get(0));//index of first window is '0'
		//now close the current tab ...browser will automatically close
		driver.close();
		System.out.println("first page :-  "+driver.getTitle());//prints title of the current web page

		System.out.println("browser close");
		
		
		}

}
