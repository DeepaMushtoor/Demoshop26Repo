package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import pagelayers.AddEmployeePage;
import pagelayers.DashBoardPage;
import pagelayers.LoginPage;
import pagelayers.PimPage;

public class BasePage {
	public DashBoardPage dp;
	public WebDriver driver;
	public PimPage pm;
	public AddEmployeePage aep;

	@BeforeMethod
	public void launchBrowser()
	{
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	LoginPage lp=new LoginPage(driver);
	dp=new DashBoardPage(driver);
	pm=new PimPage(driver);
	aep=new AddEmployeePage(driver);
	lp.login("Admin","admin123");
	


	}


	@AfterMethod
	public void tearDown()
	{
		dp.clickMenuOptions();
		dp.clickLogout();
		driver.quit();
	}
}
