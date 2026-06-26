package scripts1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/radio?sublist=0");
		Thread.sleep(2000);
		WebElement rb=driver.findElement(By.xpath("//input[@value='Upi']"));
		if(rb.isDisplayed()) {
			if(rb.isEnabled())
			{
				if(rb.isSelected())
				{
					System.out.println("RADIO BUTTON IS SELECTED");
					
				}
				else {
					System.out.println("RADIO BUTTON IS NOT SELECTED");
					rb.click();
				}
			}
			else
			{
				System.out.println("RADIO BUTTON IS NOT ENABLED");
			}
		}
		else {
			System.out.println("RADIO BUTTON IS NOT DISPLAYED");
		}
driver.quit();
	}

}
