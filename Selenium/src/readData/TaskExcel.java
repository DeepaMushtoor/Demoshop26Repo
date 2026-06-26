package readData;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TaskExcel {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		FileInputStream fis=new FileInputStream("C:\\Users\\deepa\\Desktop\\TaskExcel.xlsx");
		XSSFWorkbook book =new XSSFWorkbook(fis);
		XSSFSheet sheet=book.getSheet("Sheet1");
		for(int i=0;i<=sheet.getLastRowNum();i++)
		{
			XSSFRow row=sheet.getRow(i);
			for(int j=0;j<row.getLastCellNum();j++)
			{
				XSSFCell cell=row.getCell(j);
				System.out.print(cell.getStringCellValue() + "  ");
				
			}
		
			
			System.out.println();
		}
		
		book.close();
		fis.close();

	}

}
