package Scripts;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

class ChangeSizeBrowser {
	

	public static void main(String [] args)
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
 Dimension d=new Dimension(800,500);
 driver.manage().window().setSize(d);
	}

}
