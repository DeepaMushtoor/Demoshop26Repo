package base;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderAnnotation {

	
	
	@DataProvider(name="userdata")
	public String[][] testData()
	{
		String[][] data=new String[2][3];
		data[0][0]="admin";
		data[0][1]="admin1";
		data[0][2]="admin2";
		data[1][0]="xyz";
		data[1][1]="xyz1";
		data[1][2]="xyz2";
		return data;
	}
	@Test(dataProvider="userdata")
	public void testcase(String fn,String mn,String ln)
	{
		System.out.println(fn+" "+mn+" "+ln);
	}
}