package pagelayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
private By username=By.name("username");
private By password=By.name("password");
private By loginBtn=By.xpath("//button[.=' Login ']");
private WebDriver driver;

public LoginPage(WebDriver driver)
{
	this.driver=driver;
}
public void login(String name,String pass)
{
	driver.findElement(username).sendKeys(name);
	driver.findElement(password).sendKeys(pass);
	driver.findElement(loginBtn).click();
	
}
}
