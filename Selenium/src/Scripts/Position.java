package Scripts;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Position {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com");
		Point location=driver.manage().window().getPosition();
		System.out.println(location);
		int X = location.getX();
		int Y = location.getY();
		System.out.println("X COORDINATE: "+X);
		System.out.println("Y COORDINATE: "+Y);
		driver.quit();

	}

}
