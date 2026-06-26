package Scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase22 {

	public static void main(String[] args) throws InterruptedException {
WebDriver driver=new ChromeDriver();
driver.get("https://practicetestautomation.com/practice-test-login/");
Thread.sleep(2000);
driver.findElement(By.xpath("//input[@id='username']")).sendKeys("student");
driver.findElement(By.xpath("//input[@id='password' and @type='password']")).sendKeys("Password123");
driver.findElement(By.xpath("//button[text()='Submit']")).click();
}
}
