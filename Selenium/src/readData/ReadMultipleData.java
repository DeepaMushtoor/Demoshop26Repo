package readData;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadMultipleData {

	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("./Excel/flipkart.xlsx");
		XSSFWorkbook book=new XSSFWorkbook(fis);
		XSSFSheet sheet=book.getSheet("links");
		int count = sheet.getLastRowNum();
		System.out.println(count);
		for(int i=0;i<count;i++)
		{
			XSSFRow row = sheet.getRow(i);
			XSSFCell cell=row.getCell(0);
			String data = cell.getStringCellValue();
			System.out.println(data);
			
		}
book.close();
fis.close();
	}

}
