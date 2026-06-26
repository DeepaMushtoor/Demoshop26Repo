package Scripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigate {

	public static void main(String[] args) throws InterruptedException {
			WebDriver driver =new ChromeDriver();
			driver.navigate().to("https://www.facebook.com");
			driver.navigate().back();
			Thread.sleep(1000);
			driver.navigate().forward();
			Thread.sleep(1000);
			driver.navigate().refresh();
			Thread.sleep(1000);
			driver.quit();

	}

}
