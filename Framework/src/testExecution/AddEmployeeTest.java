package testExecution;

import org.testng.annotations.Test;

import base.BasePage;

public class AddEmployeeTest extends BasePage
{
	@Test
public void addEmp()
{
	dp.clickPim();
	pm.clickAddEmp();
	aep.addEmployee("admin","adminTest");
	System.out.println("Employee Added Successfully");
}


}
