package handlingPopups;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConfirmationPopups {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("https://demoapps.qspiders.com/ui/alert/prompt?sublist=1");
	driver.findElement(By.xpath("(//input[@type='checkbox'])[1]")).click();
	driver.findElement(By.id("deleteButton")).click();
	Alert popup = driver.switchTo().alert();
	System.out.println(popup.getText());
	popup.sendKeys("Yes");
	popup.accept();
	//popup.dismiss();
	
	
	
}
	
	
	
}
