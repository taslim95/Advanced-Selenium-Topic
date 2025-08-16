import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTestCase {

	public static void main(String[] args) {
		//launch Chromebrowser
				System.setProperty("webdriver.chrome.driver", "C:\\Users\\Hp\\Desktop\\CodeStudio\\Drivers\\chromedriver.exe");
				WebDriver driver=new ChromeDriver();
				System.out.println("driver launched");
				//driver.navigate().to("https://www.google.com");
			//driver.get("https://www.saucedemo.com");
				String title=driver.getTitle();//title stored in String
				System.out.println("title of the page is " + title);//
				System.out.println("Title is printed");
				//Capture Url of the Web Page
				String url=driver.getCurrentUrl();
				System.out.println("The Url of the WEBPAGE is "+ url);
				System.out.println("Url captured");
				String PageSource=driver.getPageSource();
				System.out.println("The pagesource  is "+ PageSource);
				System.out.println("pagesource  captured");
			driver.close();//driver closed the chrome closed
	}

}
