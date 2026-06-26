package scripts1;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DisabledElement {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("");
		Thread.sleep(2000);
		//BY USING ID
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("document.getElementById('un').value='admin'");
		

	}

}
