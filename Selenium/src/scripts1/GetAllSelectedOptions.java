package scripts1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetAllSelectedOptions {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/deepa/Desktop/Selenium/DROPDOWN.HTML");
		Thread.sleep(2000);
		WebElement dropdown = driver.findElement(By.id("Country"));
		Select s=new Select(dropdown);
		s.selectByIndex(0);
		s.selectByIndex(2);
		s.selectByIndex(3);
		List<WebElement> options = s.getAllSelectedOptions();
		for(int i=0;i<options.size();i++)
		{
			WebElement option = options.get(i);
			System.out.println(option.getText());
		}
driver.quit();
	}

}
