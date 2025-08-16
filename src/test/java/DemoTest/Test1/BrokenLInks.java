package DemoTest.Test1;

import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLInks {
public static void main(String[] args) {
	//launch browser
	System.setProperty("webdriver.chrome.driver", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
	WebDriver driver=new ChromeDriver();
	//amximize chrome Browser
	driver.manage().window().maximize();
		//wait 10 seconds
	driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
	//open web page---http://www.deadlinkcity.com/
		driver.get("http://www.deadlinkcity.com/");
		//find hyperlinks
		//list of webElements
		List <WebElement> linkList=driver.findElements(By.tagName("a"));
		int resCode=200;// 200 response codes are for valid links and 400 response codes are for invalid links or Broken links
		int brokenLinkCnt=0;//for broken links here initialisation is from zero for Counting
		System.out.println("Total links present on WebPAge : "+linkList.size());//to print total number of link present on the webpage
		
		for (WebElement element:linkList)
		{
			String url=element.getAttribute("href");
			try {
				URL urlLink=new URL(url);
				HttpURLConnection huc=(HttpURLConnection)urlLink.openConnection();
				huc.setRequestMethod("HEAD");
				huc.connect();
				resCode=huc.getResponseCode();
				if(resCode>=400) {
					System.out.println(url +"  :link is Broken");
					brokenLinkCnt ++;
				}
			}
			catch(MalformedURLException e) {
				
			}
			catch(Exception e) {
				
			}
		}
		System.out.println("Total number of Broken Links : -"+brokenLinkCnt);//to print total number of broken links
		
		driver.close();
	
}
}
