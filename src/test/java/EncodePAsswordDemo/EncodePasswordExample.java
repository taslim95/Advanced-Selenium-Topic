package EncodePAsswordDemo;

import java.time.Duration;

import org.apache.commons.codec.binary.Base64;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class EncodePasswordExample {
	public static void main(String[] args) {
		//encode Password
		//		String password="admin123";
		//		//encode Base64-- Accept byte Array type parameters Only...so we need to pass only Byte array type parameter
		//	byte[] encodePassword =	Base64.encodeBase64(password.getBytes());//  "YWRtaW4xMjM=" //password.getBytes()-- is used to convert the method in Byte format
		//		System.out.println("encoded password in string Format   : " +new String (encodePassword));//we need to convert the byte in to string here to pass the data in order to be visible
		/*by using the encoded string login to the Webpage
		//*/
		//1.Launch Chrome Browser using Web Driver Manager
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		//implipcit wait to Avoid Synchronization issues
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		//open Webapge url
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		//enter username by decode password
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		System.out.println("Username Entered");
		//enter Password
		//1.decode Password
		byte[] decodedPassword=Base64.decodeBase64("YWRtaW4xMjM=");//password Decoded
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(new String (decodedPassword));
		System.out.println("password Entered");

		//click on Login Btn
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		System.out.println("login Successfull");
		driver.quit();
		System.out.println("browser Closed");


	}

}