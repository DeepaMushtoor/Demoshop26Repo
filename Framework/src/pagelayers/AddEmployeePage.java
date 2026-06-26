package pagelayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddEmployeePage {
	
	
private By firstNameTf=By.name("firstName");
private By lastNameTf=By.name("lastName");
private By submitBtn=By.xpath("//button[@type='submit' and .=' Save ']");
private WebDriver driver;
public AddEmployeePage(WebDriver driver)
{
	this.driver=driver;
}
public void addEmployee(String firstname,String lastname)
{
	driver.findElement(firstNameTf).sendKeys(firstname);
	driver.findElement(lastNameTf).sendKeys(lastname);
	driver.findElement(submitBtn).click();
	
}
}
