package Scripts;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DragBrowser {
public static void main(String [] args)
{
 WebDriver driver=new ChromeDriver();
	driver.get("https://www.zomato.com");
Point p=new Point(300,80);
	driver.manage().window().setPosition(p);
	driver.quit();
}
}
