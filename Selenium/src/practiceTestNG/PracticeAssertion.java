package practiceTestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PracticeAssertion {
WebDriver driver;
@BeforeMethod
public void launchBrowser()
{
	 driver=new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 driver.get("https://practicetestautomation.com/practice-test-login/");
	 
}
	@Test
	public void isDisplayed()
	{

	WebElement un = driver.findElement(By.id("username"));
	WebElement pwd = driver.findElement(By.id("password"));
	WebElement sbt = driver.findElement(By.id("submit"));
	Assert.assertEquals(un.isDisplayed(), true);
	Assert.assertEquals(pwd.isDisplayed(), true);
	Assert.assertEquals(sbt.isDisplayed(),true);
	}
	@Test
	public void login()
	{
		 driver.findElement(By.id("username")).sendKeys(" student");
		 driver.findElement(By.id("password")).sendKeys(" Password123");
		 driver.findElement(By.id("submit")).click();
		String expectedResult = "Test Login | Practice Test Automation";
		Assert.assertEquals(driver.getTitle(),expectedResult);
	}
	@Test
	public void url()
	{
		String expectedResult1="https://practicetestautomation.com/practice-test-login/";
		Assert.assertEquals(driver.getCurrentUrl(),expectedResult1);
	}
	@AfterMethod
	public void close()
	{
		driver.quit();
	}
	
	
	
	
	
}
