package pagelayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PimPage {

private WebDriver driver;
private By addemp=By.xpath("//a[.='Add Employee']");

public PimPage(WebDriver driver)
{
	this.driver=driver;
}

public void clickAddEmp()
{
	driver.findElement(addemp).click();
}
}
