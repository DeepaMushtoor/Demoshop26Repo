package Scripts;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class TaskRa {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://automationexercise.com/");
		Thread.sleep(2000);
		System.out.println("Title of the page is :   "+driver.getTitle());
		driver.findElement(By.xpath("//a[@href='/login']")).click();
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Varun_DhD");
		driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("varuu7899@gmail.com");
		driver.findElement(By.xpath("//button[.='Signup']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='id_gender1']")).click();
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("DEEPA");
		WebElement dropdown = driver.findElement(By.xpath("//select[@id='days']"));
		Select s=new Select(dropdown);
		s.selectByIndex(4);
		Thread.sleep(1000);
		WebElement dropdown1 = driver.findElement(By.xpath("//select[@id='months']"));
		Select s1=new Select(dropdown1);
		s1.selectByValue("10");
		Thread.sleep(1000);
		WebElement dropdown2 = driver.findElement(By.xpath("//select[@id='years']"));
		Select s2=new Select(dropdown2);
		s2.selectByValue("1999");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='newsletter']")).click();
		driver.findElement(By.xpath("//input[@id='optin']")).click();
		driver.findElement(By.xpath("//input[@id='first_name']")).sendKeys("DEEPA");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='last_name']")).sendKeys("MUSHTOOR");
		driver.findElement(By.xpath("//input[@id='company']")).sendKeys("MUSHTOORSS");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='address1']")).sendKeys("IBCOLONY");
		driver.findElement(By.xpath("//input[@id='address1']")).sendKeys("NEAR ATITHI HOTEL");
		Thread.sleep(1000);
		WebElement dropdown3 = driver.findElement(By.xpath("//select[@id='country']"));
		Select s3=new Select(dropdown3);
		s3.selectByIndex(0);
		driver.findElement(By.xpath("//input[@id='state']")).sendKeys("Karnataka");
		driver.findElement(By.xpath("//input[@id='city']")).sendKeys("Raichur");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='zipcode']")).sendKeys("584101");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='mobile_number']")).sendKeys("9148191889");
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[@class='btn btn-default'])[1]")).click();
	WebElement txt = driver.findElement(By.xpath("//h2[@data-qa='account-created']"));
	System.out.println("ACCOUNT CREATED MSG:  "+txt.getText());
	TakesScreenshot ts = (TakesScreenshot)driver;
	File temp = ts.getScreenshotAs(OutputType.FILE);
	File perm = new File("./screenshot/account.png");
	FileHandler.copy(temp,perm);
	driver.quit();
	
	
		
		
		
		
		
		
		
		
}
}