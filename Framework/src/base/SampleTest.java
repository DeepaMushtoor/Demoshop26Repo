package base;

import org.testng.annotations.Test;

public class SampleTest {

	
	@Test(dataProvider="userdata",dataProviderClass=DataProviderAnnotation.class)
	public void testcase1(String fn,String mn,String ln)
	{
		System.out.println(fn+"  "+mn+"  "+ln);
	}

	
}
