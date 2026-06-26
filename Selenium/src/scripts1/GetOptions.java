package scripts1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetOptions {

	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.get("file:///C:/Users/deepa/Desktop/Selenium/DROPDOWN.HTML");
		WebElement dropdown = driver.findElement(By.id("Country"));
		Select s=new Select(dropdown);
		List<WebElement> options = s.getOptions();
		ArrayList<String> al=new ArrayList<String>();
		for(WebElement option:options)
		{
			String txt = option.getText();
			al.add(txt);
			System.out.println(txt);
		}
		Collections.sort(al);
		System.out.println("=========================");
		for(String a:al)
		{
			System.out.println(a);
		}
driver.quit();
	}

}
