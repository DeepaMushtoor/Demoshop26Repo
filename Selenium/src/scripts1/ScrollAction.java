package scripts1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollAction {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.netflix.com/in/");
		Thread.sleep(2000);
		Actions act=new Actions(driver);
		act.scrollByAmount(0, 600).perform();//vertical scroll down
		Thread.sleep(1000);
		act.scrollByAmount(0, -600).perform();//vertical scroll up

	}

}
