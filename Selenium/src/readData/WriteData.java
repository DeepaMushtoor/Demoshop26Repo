package readData;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteData {

	public static void main(String[] args) throws IOException {
		XSSFWorkbook book =new XSSFWorkbook();
		XSSFSheet sheet=book.createSheet("data");
		XSSFRow row=sheet.createRow(0);
		XSSFCell cell=row.createCell(0);
		cell.setCellValue("test");
		FileOutputStream fos=new FileOutputStream("./Excel/Output.xlsx");
		book.write(fos);
		book.close();
		fos.close();
		System.out.println("Data is written");
		

	}

}
