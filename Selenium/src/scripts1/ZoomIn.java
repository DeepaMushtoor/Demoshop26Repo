package scripts1;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;

public class ZoomIn {


	public static void main(String[] args) throws InterruptedException {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.facebook.com/login/?next=https%3A%2F%2Fwww.facebook.com%2F");
			Thread.sleep(2000);
			JavascriptExecutor js=(JavascriptExecutor)driver;
			js.executeScript("document.body.style.zoom='280%'");//ZoomIn
			js.executeScript("document.body.style.zoom='50%'");//ZoomOut
			

	}

}
