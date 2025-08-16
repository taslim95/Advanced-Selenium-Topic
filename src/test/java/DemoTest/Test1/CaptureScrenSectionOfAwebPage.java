package DemoTest.Test1;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureScrenSectionOfAwebPage {

	public static void main(String[] args) throws IOException {
		//launch browser
				System.setProperty("webdriver.chrome.driver", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
				WebDriver driver=new ChromeDriver();
				//maximize chrome Browser
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
				//open web page-- https://www.facebook.com/
				driver.get("https://www.facebook.com/");
				//capture  particular WebElement screenshot
				//step 1--convert web driver Object to TakesScreenShot interface
				WebElement section =driver.findElement(By.xpath("//img[@class='fb_logo _8ilh img']"));
				//step 2:- call getScreenshot method to create image file
				File src=section.getScreenshotAs(OutputType.FILE);//source file
				File dst=new File("C:\\Users\\Hp\\Desktop\\CodeStudio\\Test1\\Screenshots\\section.png");//add file name in the path maunually 
				//step 3:- Copy image file to destination  --- to use FileUtils  add first Apache Commons io dependency in your package
				FileUtils.copyFile(src, dst);

			}

	}


