package DemoTest.Test1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTestCase {

	public static void main(String[] args) {
//launch chrome browser
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
WebDriver driver=new ChromeDriver();
//open swg lab page
driver.get("http://www.saucedemo.com");
//locate username
driver.findElement(By.cssSelector("input#user-name")).sendKeys("standard_user");
//locate- password tag
driver.findElement(By.cssSelector("input[name=password]")).sendKeys("secret_sauce");
//locate login button using tag.value of class name
driver.findElement(By.cssSelector("input.submit-button")).click();
//switch to product page
String currentWindowHandle=driver.getWindowHandle();
driver.switchTo().window(currentWindowHandle);
//add to cart--- using tagName----tag.valueClass[attribute=value]
driver.findElement(By.cssSelector("button.btn[name=add-to-cart-sauce-labs-backpack]")).click();
//tag[attribute$=substring]------coustomized loactor
driver.findElement(By.cssSelector("button[name$=light")).click();



}

}
