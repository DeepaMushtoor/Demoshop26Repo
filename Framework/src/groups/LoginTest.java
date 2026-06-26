package groups;

import org.testng.annotations.Test;

public class LoginTest {

	
	
	@Test(groups="smoke")
	public void smoketc()
	{
		System.out.println("This is smoke TC Of LoginTest");
	}
	@Test(groups="functional")
	public void functionaltc()
	{
		System.out.println("This is functional TC Of LoginTest");
	}
	@Test(groups="integration")
	public void integrationtc()
	{
		System.out.println("This is integration TC Of LoginTest");
	}
	@Test(groups="e2e")
	public void e2etc()
	{
		System.out.println("This is e2e TC Of LoginTest");
	}
	
	
	
	
	
}
