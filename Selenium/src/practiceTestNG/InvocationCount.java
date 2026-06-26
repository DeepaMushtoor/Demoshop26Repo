package practiceTestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class InvocationCount {

	
	@Test
	public void tc_1()
	{
		
		Reporter.log("tc1 is pass",true);
		
		
	}
	@Test(invocationCount=2)
	public void tc_2()
	{
		
		Reporter.log("tc2 is pass",true);
		
		
	}
	
	
	
	
	
}
