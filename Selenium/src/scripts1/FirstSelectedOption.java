package scripts1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstSelectedOption {

	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.get("file:///C:/Users/deepa/Desktop/Selenium/DROPDOWN.HTML");
		WebElement dropdown = driver.findElement(By.id("Country"));
		
		
		

	}

}
