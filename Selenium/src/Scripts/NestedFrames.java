package Scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedFrames {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("file:///C:/Users/deepa/Desktop/Selenium/mainpage.html");
	Thread.sleep(2000);
	driver.findElement(By.id("fn")).sendKeys("Deepa");
	driver.switchTo().frame(0);
	Thread.sleep(1000);
	driver.findElement(By.id("mn")).sendKeys("Varun");
	driver.switchTo().frame("f2");
	Thread.sleep(1000);
	driver.findElement(By.id("ln")).sendKeys("Mushtoor");

	}

}
