package scripts1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TaskFlipkart {

		public static void main(String[] args) throws InterruptedException {
			WebDriver driver=new ChromeDriver();
			driver.get("https://www.flipkart.com/");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']")).sendKeys("Shoes");
			driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("//button[1]")).click();
			Thread.sleep(2000);
		List<WebElement> elements = driver.findElements(By.xpath("//div[@class='Fo1I0b']"));
		for(WebElement element:elements)
		{
			String text = element.getText();
			if(!text.isEmpty()&&text!="")
			{
				System.out.println(text);
			}
		}
List<WebElement> price = driver.findElements(By.xpath("//div[@class='hZ3P6w']"));
for(WebElement element:price)
{
	String cost = element.getText();
	if(!cost.isEmpty()&&cost!="")
	{
		System.out.println(cost);
	}
}
Thread.sleep(2000);
driver.quit();
	}

}
