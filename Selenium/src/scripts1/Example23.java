package scripts1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Example23 {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver =new FirefoxDriver();
	driver.get("https://webdriveruniversity.com/Contact-Us/contactus.html");
	Thread.sleep(2000);
	 WebElement form = driver.findElement(By.id("contact_form"));
	 form.findElement(By.name("first_name")).sendKeys("Virat");
	 form.findElement(By.name("last_name")).sendKeys("Kohli");
	 form.findElement(By.name("email")).sendKeys("ViratKohli18@gmail.com");
	 form.findElement(By.xpath("//input[@type='submit']")).submit();
	 Thread.sleep(2000);
	 driver.quit();
	 
	 
	 
}
}
