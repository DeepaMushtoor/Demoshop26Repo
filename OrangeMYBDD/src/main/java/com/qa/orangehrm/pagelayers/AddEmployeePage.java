package com.qa.orangehrm.pagelayers;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddEmployeePage {
	private By firstName_TF=By.name("firstName");
	private By middleName_TF=By.name("middleName");
	private By lastName_TF=By.name("lastName");
	private By save_Btn=By.xpath("//button[@type='submit']");
	
	private WebDriver driver;
	public AddEmployeePage(WebDriver driver)
	{
		this.driver=driver;
	}
	public void enterEmployeeDetails(String firstName,String middleName,String lastName)
	{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.visibilityOfElementLocated(firstName_TF));
		driver.findElement(firstName_TF).sendKeys(firstName);
		driver.findElement(lastName_TF).sendKeys(lastName);
		driver.findElement(middleName_TF).sendKeys(middleName);
	}
	public void clickSaveBtn()
	{
	
		driver.findElement(save_Btn).click();
	}
	
}
