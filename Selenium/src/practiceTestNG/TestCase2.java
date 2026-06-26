package practiceTestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestCase2 {

	
	

	@Test
	public void tc_3()
	{
		
		Reporter.log("tc3 is pass",true);
		
		
	}

	@Test(enabled=false)
	public void tc_4()
	{
		
		Reporter.log("tc4 is pass",true);
		
		
	}

	
	
	
}
