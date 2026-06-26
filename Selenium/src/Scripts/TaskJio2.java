package Scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TaskJio2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.jio.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[.='Mobile']")).click();
		driver.findElement(By.xpath("//div[text()='Recharge']")).click();
		driver.findElement(By.xpath("//input[@id='submitNumber']")).sendKeys("9148191889");
		driver.findElement(By.xpath("//button[@class='jds_fullWidth__1ucQu j-button j-button-size__medium primary' and @aria-label='Continue' ]")).click();


	}

}
