package DemoTest.Test1;
import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
//import java.awt.Robot;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
public class fileUploadUsingJavaScript {
//	public static void main(String[] args) throws AWTException, InterruptedException {
//		//launch browser
//		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
//		WebDriver driver=new ChromeDriver();
//		//maximize chrome Browser
//		driver.manage().window().maximize();
//		//wait 10 seconds
//		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
//		//open web page-https://demoqa.com/upload-download
//		driver.get("https://demoqa.com/upload-download");
//		//find web element choose file
//		//1st Approach
//		//driver.findElement(By.xpath("//input[@id='uploadFile']")).sendKeys("C:\\Users\\Hp\\Desktop\\QA.pdf");
//		/*we can only transfer the file by Sendkeys() only when there is --type="file"-- in html Source code
//		 * 2nd Approach---
//		 * if type= "file" is not there is HTMl source Code Then We will be Using Robot class for file Uploading
//		 * to upload file using Robot class we need to copy the file path in ClipBoard using CTRL+C then Paste the Path using 
//		 * CTRL+V during the automation
//		 * */
//		//2nd Approach
//		WebElement button=driver.findElement(By.xpath("//input[@id='uploadFile']"));
//		JavascriptExecutor jse=(JavascriptExecutor)driver;
//		jse.executeScript("arguments[0].click();",button);
//		//creating object of Robot class
//		Robot rb=new Robot();
//		rb.delay(2000);//delay() using because sometimes it delays during the open of file browser
//		//copy the file path in the clipBoard-- using StringSelection CLass
//		StringSelection ss=new StringSelection("C:\\Users\\Hp\\Desktop\\QA.pdf");
//		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
//		//now --paste the file.. using CTRL+V action to paste//
//		rb.keyPress(KeyEvent.VK_CONTROL);//for CTRL key
//		rb.keyPress(KeyEvent.VK_V);//for V key ---for pasting the path using Robot class
//		//after Key press we also need to release the key it is mandatory
//		rb.keyRelease(KeyEvent.VK_CONTROL);
//		rb.keyRelease(KeyEvent.VK_V);
//		//now press Enter key using Robot Class
//		rb.keyPress(KeyEvent.VK_ENTER);
//		rb.keyRelease(KeyEvent.VK_ENTER);
//		System.out.println("File uploaded");
//		Thread.sleep(10000);
//		//driver.close();
//		System.out.println(" Browser is closed ");
//	}
	public static void main(String[] args) throws AWTException, InterruptedException {
		//launch browser
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		//maximize chrome Browser
		driver.manage().window().maximize();
		//wait 10 seconds
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		//open web page-https://demoqa.com/upload-download
		driver.get("https://demoqa.com/upload-download");
		//find web element choose file
		//1st Approach
		//driver.findElement(By.xpath("//input[@id='uploadFile']")).sendKeys("C:\\Users\\Hp\\Desktop\\QA.pdf");
		/*we can only transfer the file by Sendkeys() only when there is --type="file"-- in html Source code
		 * 2nd Approach---
		 * if type= "file" is not there is HTMl source Code Then We will be Using Robot class for file Uploading
		 * to upload file using Robot class we need to copy the file path in ClipBoard using CTRL+C then Paste the Path using 
		 * CTRL+V during the automation
		 * */
		//2nd Approach
		JavascriptExecutor jse=(JavascriptExecutor)driver;
		jse.executeScript("window.scrollBy(0,100)");
		//copy the file path in the clipBoard-- using StringSelection CLass
		StringSelection ss=new StringSelection("C:\\Users\\Hp\\Desktop\\QA.pdf");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
		WebElement button=driver.findElement(By.xpath("//input[@id='uploadFile']"));
		Actions act=new Actions(driver);
		act.moveToElement(button).click().perform();
		//creating object of Robot class
		Robot rb=new Robot();
		rb.delay(2000);//delay() using because sometimes it delays during the open of file browser
		//now --paste the file.. using CTRL+V action to paste//
		rb.keyPress(KeyEvent.VK_CONTROL);//for CTRL key
		rb.keyPress(KeyEvent.VK_V);//for V key ---for pasting the path using Robot class
		//after Key press we also need to release the key it is mandatory
		rb.keyRelease(KeyEvent.VK_CONTROL);
		rb.keyRelease(KeyEvent.VK_V);
		//now press Enter key using Robot Class
		rb.keyPress(KeyEvent.VK_ENTER);
		rb.keyRelease(KeyEvent.VK_ENTER);
		System.out.println("File uploaded");
		Thread.sleep(10000);
		//driver.close();
		System.out.println(" Browser is closed ");
	}
	
}
