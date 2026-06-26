package Scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class RegisterNaukri {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new FirefoxDriver();
		driver.get("https://www.naukri.com/registration/createAccount?othersrcp=22724&wExp=N&utm_source=google&utm_medium=cpc&utm_content=Sitelink-2&gad_source=1&gad_campaignid=23659257332&gclid=EAIaIQobChMIkfjSguzLkwMVW6dmAh0hzQlpEAAYASABEgKSSfD_BwE");
         Thread.sleep(2000);
         driver.findElement(By.id("name")).sendKeys("Deepa");
         Thread.sleep(2000);
         driver.findElement(By.id("email")).sendKeys("dee111@gmail.com");
         Thread.sleep(2000);
         driver.findElement(By.id("password")).sendKeys("1234567");
         Thread.sleep(2000);
         driver.findElement(By.id("mobile")).sendKeys("9148191886");
         Thread.sleep(2000);
         driver.findElement(By.cssSelector(".main-2")).click();
         Thread.sleep(2000);
         driver.findElement(By.cssSelector(".chk-label ")).click();
         Thread.sleep(2000);
         driver.findElement(By.className("submitbtn resman-btn-primary resman-btn-regular")).click();
         
         
         
         
         

	}

}
