package testExecution;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BasePage;

public class DashBoardTest extends BasePage{
	@Test
public void verifyDashBoard()
{
	Assert.assertEquals(dp.getDashboardIsDisplayed(), true);
	System.out.println("DashBoard is Verified");
}
}
