package Scripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ExampleQ {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.zomato.com");
		driver.manage().window().minimize();
		Thread.sleep(2000);
	String url=driver.getCurrentUrl();
		System.out.println("THIS IS THE CURRENT URL "+ url);
		driver.manage().window().maximize();
		Thread.sleep(2000);
	String	title=driver.getTitle();
	System.out.println("THIS IS THE TITLE"+ title);
		driver.manage().window().fullscreen();
		Thread.sleep(2000);
		driver.quit();

	}

}
