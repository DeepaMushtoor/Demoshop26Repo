package Scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/deepa/Desktop/Basic%20Page.html");
		Thread.sleep(1000);
		driver.findElement(By.id("net")).click();
		Thread.sleep(1000);
		driver.quit();


	}

}
