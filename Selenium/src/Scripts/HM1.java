package Scripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HM1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/deepa/Desktop/Selenium/Checkbox.html");
		Thread.sleep(2000);
		 List<WebElement> elements = driver.findElements(By.xpath("//input"));
		 int count=elements.size();
		 for(int i=0;i<count;i++)
		 {
			 if(i%2==0)
			 {
				 WebElement element = elements.get(i);
					element.click();
			 }
			
		 }
		 Thread.sleep(1000);
			driver.quit();

	}

}
