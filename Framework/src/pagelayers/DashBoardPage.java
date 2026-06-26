package pagelayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashBoardPage {
private By optionsmenu=By.xpath("//span[@class='oxd-userdropdown-tab']");
private By logout=By.xpath("//a[.='Logout']");
private By dashBoard=By.xpath("//h6[.='Dashboard']");
private By pimBtn=By.xpath("//span[.='PIM']");
private WebDriver driver;
public DashBoardPage(WebDriver driver)
{
	this.driver=driver;
}
public void clickMenuOptions()
{
	driver.findElement(optionsmenu).click();
	
}
public void clickLogout()
{
	driver.findElement(logout).click();
	
}
public boolean getDashboardIsDisplayed()
{
	return driver.findElement(dashBoard).isDisplayed();
	
}
public void clickPim()
{
	driver.findElement(pimBtn).click();
}
}