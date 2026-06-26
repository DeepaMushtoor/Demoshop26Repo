package groups;

import org.testng.annotations.Test;

public class ExcludeGroup {

	@Test(groups={"g1","g2"})
	public void smoketc()
	{
		System.out.println("This is smoke TC Of ExcludeGroupTest");
	}
	@Test(groups="g2")
	public void functionaltc()
	{
		System.out.println("This is functional TC Of ExcludeGroupTest");
	}
	@Test(groups="g1")
	public void integrationtc()
	{
		System.out.println("This is integration TC Of ExcludeGroupTest");
	}
	@Test(groups="g4")
	public void e2etc()
	{
		System.out.println("This is e2e TC Of ExcludeGroupTest");
	}
	
	
}
