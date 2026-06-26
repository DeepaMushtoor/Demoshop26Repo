package Properties;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadProperty {

	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("./Property_Files1/Config.properties");
		Properties p=new Properties();
		p.load(fis);
		String url=p.getProperty("testUrl");
		System.out.println("This is the TestUrl  "+url);
		String un=p.getProperty("testUn");
		System.out.println("This is the TestUserName  "+un);
		fis.close();

	}

}
