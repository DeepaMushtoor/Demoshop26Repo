package scripts1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TaskMap {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new FirefoxDriver();
		driver.get("https://www.google.com/maps/@13.0012817,77.5487917,14z?entry=ttu&g_ep=EgoyMDI2MDQxNS4wIKXMDSoASAFQAw%3D%3D");
		Thread.sleep(1000);
		driver.manage().window().maximize();
		driver.findElement(By.cssSelector("span[class='google-symbols NhBTye G47vBd']")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[placeholder='Choose starting point, or click on the map...']")).sendKeys("Raichur");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[placeholder='Choose destination, or click on the map...' ]")).sendKeys("Mantralaya");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("button[class='j9zajd']")).click();
		Thread.sleep(2000);
		

	}

}
