package scripts1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonDropdrownspan {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("earbuds");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
		Thread.sleep(1000);
		WebElement dropdown = driver.findElement(By.xpath("//span[@id='a-autoid-0-announce']"));
		dropdown.click();
		Thread.sleep(2000);
		WebElement dd = driver.findElement(By.xpath("//a[.='Price: Low to High']"));
		dd.click();
		Thread.sleep(2000);
		driver.quit();

	}

}
