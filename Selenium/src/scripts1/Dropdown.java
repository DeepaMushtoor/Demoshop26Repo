package scripts1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new FirefoxDriver();
		driver.get("file:///C:/Users/deepa/Desktop/Selenium/DROPDOWN.HTML");
		Thread.sleep(2000);
		WebElement dropdown = driver.findElement(By.id("Country"));
		Select s=new Select(dropdown);
		Thread.sleep(2000);
		s.selectByIndex(0);
		Thread.sleep(2000);
		s.selectByValue("l");
		Thread.sleep(2000);
		s.selectByVisibleText("DUBAI");
		s.selectByContainsVisibleText("South ");
		Thread.sleep(2000);
		//s.deselectAll();
		s.deselectByIndex(0);
		s.deselectByValue("l");
		s.deselectByVisibleText("DUBAI");
		s.deSelectByContainsVisibleText("South");
		driver.quit();
		
		
		

	}

	
}
