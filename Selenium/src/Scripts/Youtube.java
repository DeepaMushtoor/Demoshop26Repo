package Scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Youtube {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new FirefoxDriver();
		driver.get("https://www.youtube.com/");
		Thread.sleep(2000);
		driver.findElement(By.name("search_query")).sendKeys("nange allava song sanjith hegde");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("button.ytSearchboxComponentSearchButton")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("yt-formatted-string[aria-label='Sanjith Hegde -  Nange Allava | Sanjana Doss | Official Music Video 4 minutes, 10 seconds']")).click();
		driver.manage().window().fullscreen();
		

	}

}