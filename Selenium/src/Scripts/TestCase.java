package Scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/deepa/Desktop/Example.html");
		Thread.sleep(1000);
		driver.findElement(By.name("link")).click();
		Thread.sleep(1000);
		driver.quit();

	}

}
