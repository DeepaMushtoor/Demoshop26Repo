package Scripts;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SizeBrowser {
	public static void main(String [] arags)
	{
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.zomato.com");
		Dimension size =driver.manage().window().getSize();
		System.out.println(size);
		int height = size.getHeight();
		int width = size.getWidth();
		System.out.println("HEIGHT OF THE BROWSER: "+height);
		System.out.println("WIDTH OF THE BROWSER: "+width);
		driver.quit();
	}

}
