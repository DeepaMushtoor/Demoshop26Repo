package practiceTestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestCase {

	@Test
	public void tc_1()
	{
		
		Reporter.log("tc1 is pass",true);
		
		
	}
	@Test(dependsOnMethods="tc_1")
	public void tc_2()
	{
		
		Reporter.log("tc2 is pass",true);
		
		
	}
	
	
	
	
	
}
