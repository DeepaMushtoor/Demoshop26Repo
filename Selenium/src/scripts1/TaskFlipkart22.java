package scripts1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TaskFlipkart22 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
		driver.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']")).sendKeys("Mobiles");
		driver.findElement(By.xpath("//button[1]")).click();
		driver.findElement(By.xpath("(//div[@class='ybaCDx'])[1]")).click();
		Thread.sleep(1000);
		WebElement node1 = driver.findElement(By.xpath("(//div[@class='G12X4V'])[1]"));
		Actions act=new Actions(driver);
		act.clickAndHold(node1).moveByOffset(100, 0).release().perform();
			Thread.sleep(1000);
		WebElement node2 = driver.findElement(By.xpath("(//div[@class='G12X4V'])[2]"));
		Thread.sleep(1000);
		act.clickAndHold(node2).moveByOffset(-50, 0).release().perform();
		Thread.sleep(1000);
		WebElement Mobile_name = driver.findElement(By.xpath("(//div[@class='RG5Slk'])[1]"));
        String name = Mobile_name.getText();
        WebElement Mobile_price = driver.findElement(By.xpath("(//div[@class='hZ3P6w DeU9vF'])[1]"));
        String price = Mobile_price.getText();
        System.out.println("MOBILE NAME IS : "+name+" AND  MOBILE PRICE IS : "+price);
	}

}
