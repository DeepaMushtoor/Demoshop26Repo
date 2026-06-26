package scripts1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class RetrieveInfo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new FirefoxDriver();
		driver.get("https://www.youtube.com/");
		Thread.sleep(2000);
		 WebElement form = driver.findElement(By.xpath("//input[@placeholder='Search']"));
		 
		 driver.quit();

	}

}
