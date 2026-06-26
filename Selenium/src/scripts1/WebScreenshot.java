package scripts1;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class WebScreenshot {

	public static void main(String[] args) throws InterruptedException, IOException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.netflix.com/in/");
	Thread.sleep(2000);
TakesScreenshot ts	=(TakesScreenshot)driver;

File temp = ts.getScreenshotAs(OutputType.FILE);
Date d=new Date();
System.out.println(d);
String og="10:34:38";
String replaced=og.replace(":", "_");
File perm=new File("./Screenshot/replaced/defect.png");
FileHandler.copy(temp, perm);
driver.quit();


	}

}
