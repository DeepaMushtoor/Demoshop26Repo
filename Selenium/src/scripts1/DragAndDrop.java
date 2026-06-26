package scripts1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://webdriveruniversity.com/Actions/index.html");
		Thread.sleep(2000);
		WebElement src = driver.findElement(By.xpath("//b[.='DRAG ME TO MY TARGET!']"));
		WebElement dst = driver.findElement(By.id("droppable"));
		Actions act=new Actions(driver);
		act.dragAndDrop(src,dst).perform();


	}

}
