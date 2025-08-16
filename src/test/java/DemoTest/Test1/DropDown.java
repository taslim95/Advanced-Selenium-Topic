package DemoTest.Test1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {
	public static void main(String[] args) throws InterruptedException {
		//launch browser
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		//open OpenCart webpage to perform operation on WebPage
		driver.get("https://www.opencart.com/index.php?route=account/register");
		//maximize the window
		driver.manage().window().maximize();
		Thread.sleep(10000);
		//     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		WebElement element=driver.findElement(By.id("input-country"));
		//create variable for select drop down variable
		Select dropDown=new Select(element);
		dropDown.selectByVisibleText("Iceland");
		//dropdown.selectByValue("98");
		dropDown.selectByIndex(3);
		if(dropDown. isMultiple()) {

			System.out.println("Drop down is multiple");
		}
		else
			System.out.println("Drop down is not multiple");
		List <WebElement> alldropdownoptions = dropDown.getOptions();
		System.out.println("Total options:" + alldropdownoptions.size());
		for(WebElement el : alldropdownoptions )
		{
		System.out.println(el.getText());
		}
		driver.close();
	}
	}
