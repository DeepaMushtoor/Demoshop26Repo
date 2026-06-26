package practiceTestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Priority {
	@Test
	public void tc_1()
	{
		
		Reporter.log("tc1 is pass",true);
		
		
	}
	@Test(priority=2)
	public void tc_2()
	{
		
		Reporter.log("tc2 is pass",true);
		
		
	}
	@Test(priority=1)
	public void tc_3()
	{
		
		Reporter.log("tc3 is pass",true);
		
		
	}
}
