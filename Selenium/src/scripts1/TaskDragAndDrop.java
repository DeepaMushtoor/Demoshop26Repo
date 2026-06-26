package scripts1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TaskDragAndDrop {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dragDrop/dragToCorrect?sublist=2");
		Thread.sleep(2000);
		WebElement src1 = driver.findElement(By.xpath("//div[.='Mobile Charger']"));
		WebElement dst1 = driver.findElement(By.xpath("(//div[.='Mobile Accessories'])[1]"));
		Actions act=new Actions(driver);
		act.dragAndDrop(src1,dst1).perform();
		WebElement src2 = driver.findElement(By.xpath("//div[.='Mobile Cover']"));
         act.dragAndDrop(src2, dst1).perform();
         Thread.sleep(1000);
         WebElement src3 = driver.findElement(By.xpath("//div[.='Laptop Charger']"));
         WebElement dst2 = driver.findElement(By.xpath("(//div[.='Laptop Accessories'])[1]"));
         act.dragAndDrop(src3, dst2).perform();
         Thread.sleep(1000);
         WebElement src4 = driver.findElement(By.xpath("//div[.='Laptop Cover']"));
         act.dragAndDrop(src4, dst2).perform();
	}
	

}
