package PropertyGeneric;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class writingDataInPropertyFile {
	public static void main(String[] args) throws IOException{
		FileOutputStream fos =new FileOutputStream("./resources2.properties");
		Properties pro=new Properties();
		pro.setProperty("name", "Subhadip");
		pro.store(fos, "Done bro");
	}
}
