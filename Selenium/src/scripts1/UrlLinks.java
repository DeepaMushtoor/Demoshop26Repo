package scripts1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UrlLinks {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
	List<WebElement> links=driver.findElements(By.xpath("//a"));
	int count=links.size();
	System.out.println(count);
	for(int i=0;i<count;i++)
	{
WebElement link = links.get(i);
 String url = link.getAttribute("href");
 System.out.println(i+""+url);
 
	}
driver.quit();
}
}
