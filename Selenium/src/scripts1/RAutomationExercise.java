package scripts1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RAutomationExercise {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://automationexercise.com/");
		Thread.sleep(2000);
		WebElement hp = driver.findElement(By.xpath("//html[@lang='en']"));
		Thread.sleep(1000);
		if(hp.isDisplayed())
		{
			System.out.println("Home page is displayed");
		}
		Thread.sleep(1000);
		driver.findElement(By.xpath("//i[@class='fa fa-lock']")).click();
		Thread.sleep(1000);
		WebElement lp = driver.findElement(By.xpath("//h2[.='Login to your account']"));
		Thread.sleep(1000);
if(lp.isDisplayed())
{
	System.out.println("Login to your Account is Visible");
}
Thread.sleep(1000);
driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("deepa_mushtoor@gmail.com");
Thread.sleep(1000);
driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("123456");
Thread.sleep(1000);
driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();
Thread.sleep(2000);
WebElement logd = driver.findElement(By.xpath("//i[@class='fa fa-user']"));
Thread.sleep(2000);
if(logd.isDisplayed())
{
	System.out.println("Login as  user is Visible");
}
//driver.findElement(By.xpath("//a[@href='/delete_account']"));
//WebElement accdel = driver.findElement(By.xpath("//b[.='Account Deleted!']"));
//if(accdel.isDisplayed())
//{
	//System.out.println("Account Deleted is visible");
//}
driver.quit();
	}

}
