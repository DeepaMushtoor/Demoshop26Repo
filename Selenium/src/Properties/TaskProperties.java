package Properties;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class TaskProperties {

	public static void main(String[] args) throws IOException, InterruptedException {
	
	FileInputStream fis=new FileInputStream("./Property_Files1/Task.properties");
	Properties p=new Properties();
	p.load(fis);
	String url=p.getProperty("testUrl");
	XSSFWorkbook  book=new XSSFWorkbook();
	XSSFSheet sheet=book.createSheet("Shoes");
	XSSFRow row=sheet.createRow(0);
	row.createCell(0).setCellValue("Puma Shoes");
	row.createCell(1).setCellValue("Nike Shoes");
	row.createCell(2).setCellValue("Adidas Shoes");
FileOutputStream fos=new FileOutputStream("./Excel/TaskPropExcel.xlsx");
book.write(fos);
book.close();
System.out.println("Excel File Created Successfully");
	WebDriver driver=new EdgeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.flipkart.com");
	Thread.sleep(2000);
driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
String searchProduct = sheet.getRow(0).getCell(0).getStringCellValue();
System.out.println(searchProduct);
driver.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']")).sendKeys(searchProduct);
driver.findElement(By.xpath("//button[1]")).click();


	
	

	}

}
