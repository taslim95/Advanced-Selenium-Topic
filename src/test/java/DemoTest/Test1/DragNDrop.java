package DemoTest.Test1;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragNDrop {

	public static void main(String[] args) {
		//launch browser
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		//maximize chrome Browser
		driver.manage().window().maximize();
		//wait 10 seconds
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		//open web page--http://www.dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html
		driver.get("http://www.dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html");
		//find Source and Target Web Element
		WebElement source=driver.findElement(By.id("box6"));//source element--- rome
		WebElement target=driver.findElement(By.id("box106"));//target element--- italy
		//create an object of action class
		Actions act=new Actions(driver);
		//dragAndDrop(SourceElement, TargetElement)
		act.dragAndDrop(source, target).perform();
		
	}

}
