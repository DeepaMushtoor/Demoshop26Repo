package scripts1;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardActionsOnWebElement {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/deepa/Desktop/Selenium/actions.html");
		WebElement firstname = driver.findElement(By.id("fn"));
		WebElement middlename = driver.findElement(By.id("mn"));
		WebElement lastname = driver.findElement(By.id("ln"));
		firstname.sendKeys("admin");
		middlename.sendKeys("admin12");
		Thread.sleep(1000);
		Actions act=new Actions(driver);
	Action Action1 = act.keyDown(firstname,Keys.CONTROL).sendKeys("ax").keyUp(firstname,Keys.CONTROL).build();
	Action Action2 = act.keyDown(lastname,Keys.CONTROL).sendKeys("v").keyUp(lastname,Keys.CONTROL).build();
	Thread.sleep(2000);
	Action1.perform();
	Action2.perform();
	act.keyDown(middlename,Keys.CONTROL).sendKeys("ax").keyUp(middlename,Keys.CONTROL).perform();
	act.keyDown(firstname,Keys.CONTROL).sendKeys("v").keyUp(firstname,Keys.CONTROL).perform();
	Thread.sleep(1000);
	act.keyDown(lastname,Keys.CONTROL).sendKeys("ax").keyUp(lastname,Keys.CONTROL).perform();
	act.keyDown(middlename,Keys.CONTROL).sendKeys("v").keyUp(middlename,Keys.CONTROL).perform();
	
	
	
	}

}
