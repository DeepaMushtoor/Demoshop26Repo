package Properties;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class WriteData {

	public static void main(String[] args) throws IOException {
		Properties p=new Properties();
		p.setProperty("Browser", "Chrome");
		p.setProperty("testUrl", "https://www.testautomation.com");
		p.setProperty("Un", "Admin25");
		p.setProperty("psw", "D*");
		FileOutputStream fos=new FileOutputStream("./Property_Files1/Output.properties",true);
		p.store(fos, "config.details");
		System.out.println("Data is written");

	}

}
