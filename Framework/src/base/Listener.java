package base;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listener  implements ITestListener{
	public void onStart(ITestContext context)
	{
		System.out.println("Execution Started");
	}
	public void onTestStart(ITestResult result)
	{
		System.out.println(result.getName()+"Execution Started");
	}
public void onTestSuccess(ITestResult result)
{
	System.out.println(result.getName()+"is Passed");
}
public void onTestFailure(ITestResult result)
{
	System.out.println(result.getName()+"Failed");
}
public void onTestSkipped(ITestResult result)
{
	System.out.println(result.getName()+"skipped");
}
public void onFinish(ITestContext context)
{
	System.out.println("Execution is Finished");
}
	
	
	
	
}
