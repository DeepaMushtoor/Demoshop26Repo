package scripts1;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ElementScreenshot {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.netflix.com/in/");
		Thread.sleep(2000);
WebElement btn = driver.findElement(By.xpath("//a[.='Sign In']"));
File temp = btn.getScreenshotAs(OutputType.FILE);
File perm =new File("./Screenshot/Element.png");
FileHandler.copy(temp, perm);
driver.quit();

	}

}
