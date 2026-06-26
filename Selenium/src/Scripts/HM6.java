package Scripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HM6 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/deepa/Desktop/Selenium/Checkbox.html");
		Thread.sleep(2000);
		 List<WebElement> elements = driver.findElements(By.xpath("//input"));
		 int count=elements.size();
		 for(WebElement element:elements)
		 {
			
			element.click();
	
		 }
		 Thread.sleep(1000);
			driver.quit();
	}



}


