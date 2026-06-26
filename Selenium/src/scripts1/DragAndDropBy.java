package scripts1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropBy {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dragDrop?sublist=0");
		Thread.sleep(2000);
		WebElement dragme = driver.findElement(By.xpath("(//div[.='Drag Me'])[5]"));
		Actions act=new Actions(driver);
		act.dragAndDropBy(dragme,80,80).perform();

	}

}
