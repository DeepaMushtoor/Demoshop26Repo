package scripts1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class TaskDropdown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/dropdown?sublist=0");
		Thread.sleep(2000);
		WebElement dropdown = driver.findElement(By.id("select3"));
		Select s=new Select(dropdown);
		Thread.sleep(2000);
		s.selectByValue("India");
		Thread.sleep(2000);
		WebElement dropdown1 = driver.findElement(By.id("select5"));
		Select d=new Select(dropdown1);
		d.selectByValue("Karnataka");
		Thread.sleep(2000);
	WebElement dropdown2 = driver.findElement(By.xpath("//label[.='City']/following-sibling::select"));
		Select v=new Select(dropdown2);
		v.selectByValue("Raichur");
		
		
		
		

	}

}
