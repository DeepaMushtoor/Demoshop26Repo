package groups;

import org.testng.annotations.Test;

public class LogoutTest {

	@Test(groups="smoke")
	public void smoketc()
	{
		System.out.println("This is smoke TC Of LogoutTest");
	}
	@Test(groups="functional")
	public void functionaltc()
	{
		System.out.println("This is functional TC Of LogoutTest");
	}
	@Test(groups="integration")
	public void integrationtc()
	{
		System.out.println("This is integration TC Of LogoutTest");
	}
	@Test(groups="e2e")
	public void e2etc()
	{
		System.out.println("This is e2e TC Of LogoutTest");
	}
	
	
	
}
