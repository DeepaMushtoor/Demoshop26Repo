package readData;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class TaskWriteData {

	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("./Excel/Testdata.xlsx");
		XSSFWorkbook book =new XSSFWorkbook(fis);
		XSSFSheet sheet=book.getSheet("sheet1");
		XSSFRow row_0=sheet.getRow(0);
		XSSFRow row_1=sheet.getRow(1);
		XSSFRow row_2=sheet.getRow(2);
		XSSFCell cell_a=row_0.createCell(2);
		cell_a.setCellValue("Pass");
		XSSFCell cell_b=row_1.createCell(2);
		cell_b.setCellValue("Fail");
		XSSFCell cell_c=row_2.createCell(2);
		cell_c.setCellValue("Pass");
		FileOutputStream fos =new FileOutputStream("./Excel/Testdata.xlsx");
		book.write(fos);
	     book.close();
	    fis.close();
	    fos.close();

	}

}
