package Scripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Example {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.com");
		Thread.sleep(2000);
		String title=driver.getTitle();
		System.out.println("THIS IS THE TITLE"+ title);
		String url=driver.getCurrentUrl();
		System.out.println("THIS IS THE CURRENT URL"+url);
		Thread.sleep(2000);
		driver.quit();

	}

}
