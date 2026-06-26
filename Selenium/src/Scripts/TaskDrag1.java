package Scripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TaskDrag1 {

	public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.globalsqa.com/demo-site/draganddrop");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.manage().window().maximize();
	WebElement frame=driver.findElement(By.xpath("(//iframe[@class='demo-frame'])[1]"));
	driver.switchTo().frame(frame);
	WebElement src1 = driver.findElement(By.xpath("//img[@src='images/high_tatras_min.jpg']"));
	 WebElement src2 = driver.findElement(By.xpath("//img[@src='images/high_tatras2_min.jpg']"));
	WebElement dst = driver.findElement(By.xpath("//div[@class='ui-widget-content ui-state-default ui-droppable']"));
	Actions act=new Actions(driver);
	act.dragAndDrop(src1, dst);
	act.dragAndDrop(src2, dst);
	System.out.println("Images are drag and dropped");
	driver.quit();
	
	

	}

}
