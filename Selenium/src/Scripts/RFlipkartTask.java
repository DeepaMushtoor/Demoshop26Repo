package Scripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RFlipkartTask {

	public static void main(String[] args) throws InterruptedException {
WebDriver driver=new ChromeDriver();
driver.get("https://www.flipkart.com/");
Thread.sleep(2000);
driver.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']")).sendKeys("Titan Raga watches");
Thread.sleep(2000);
driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
Thread.sleep(1000);
driver.findElement(By.xpath("//button[1]")).click();
Thread.sleep(2000);
 List<WebElement> elements = driver.findElements(By.xpath("//div[@class='hZ3P6w']"));
 String element1=elements.get(0).getText();
 element1 =element1.replace("₹", "").replace(",", "");
 String element2=elements.get(1).getText();
 element2=element2.replace("₹", "").replace(",", "");
 int price1=Integer.parseInt(element1);
 int price2=Integer.parseInt(element2);
 System.out.println(price1);
 System.out.println(price2);
 if(price1<price2)
 {
	System.out.println("Lowest price is: "+price1); 
 }
 else
 {
	 System.out.println("Lowest price is: " +price2);
 }
 Thread.sleep(2000);
 driver.quit();
	}

}
