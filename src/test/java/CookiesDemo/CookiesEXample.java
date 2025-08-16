package CookiesDemo;

import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CookiesEXample {
public static void main(String[] args) {
	//launch Browser
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	//open Url
	driver.get("https://www.amazon.in/");
	//capture all cookies
	Set <Cookie> cookiesList=driver.manage().getCookies();//returns all cookies Names in List Form
	//print Size/number OF cookies
System.out.println("Size before Adding New cookie : "+cookiesList.size());	//no.of Cookie before Adding New One
//print value of each ccokis and name by using For Each Loop
for (Cookie ck:cookiesList) {
	System.out.println(ck.getName()+"  "+ck.getValue());
}
//get Specific Cookie according to name
System.out.println(driver.manage().getCookieNamed("i18n-prefs"));
//create Cookie
//1.create Object Than perform operation
Cookie cookieObj=new Cookie("TestCookie","www.amazon.in");
//2.Add Cookie to Browser
driver.manage().addCookie(cookieObj);
//capture all cookies 
 cookiesList=driver.manage().getCookies();//returns all cookies Names in List Form after Adding Cookies
	//print Size/number OF cookies after Adding The NEw Cookie
System.out.println("Size After Adding New cookie : "+cookiesList.size());	//no.of Cookie before Adding New One
//print value of each ccokis and name by using For Each Loop
for (Cookie ck:cookiesList) {
	System.out.println(ck.getName()+"  "+ck.getValue());
}
//delete cookie
//driver.manage().deleteCookie(cookieObj);
driver.manage().deleteAllCookies();//delete ll cookies
//print Size/number OF cookies
System.out.println("AFter Deleting New cookie the size : "+cookiesList.size());	//no.of Cookie before Adding New One
//print value of each ccokis and name by using For Each Loop
for (Cookie ck:cookiesList) {
	System.out.println(ck.getName()+"  "+ck.getValue());
}
driver.quit();	
}
}
