package readData;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WriteMultipleData {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		List<WebElement> links = driver.findElements(By.xpath("//a"));
		XSSFWorkbook book=new XSSFWorkbook();
		XSSFSheet sheet=book.createSheet("links");
		for(int i=0;i<links.size();i++)
		{
			WebElement link = links.get(i);
			String url = link.getAttribute("href");
			XSSFRow row=sheet.createRow(i);
			XSSFCell cell=row.createCell(0);
			cell.setCellValue(url);
			
		}
FileOutputStream fos=new FileOutputStream("./Excel/flipkart.xlsx");
book.write(fos);
book.close();
fos.close();
System.out.println("Data is Written");
driver.quit();

	}

}
