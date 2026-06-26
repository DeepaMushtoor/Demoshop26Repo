package scripts1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class Slider {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new FirefoxDriver();
		driver.get("https://www.globalsqa.com/demo-site/sliders/#Range");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		WebElement slider_node = driver.findElement(By.xpath("//div[@id='slider-range']/span[1]"));
		Thread.sleep(2000);
		Actions act=new Actions(driver);
		act.clickAndHold(slider_node).release().perform();


	}

}
