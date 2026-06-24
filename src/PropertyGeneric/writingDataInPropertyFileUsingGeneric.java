package PropertyGeneric;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class writingDataInPropertyFileUsingGeneric {
	

	public Object writeUsingGeneric(String key, String value) throws IOException {
		FileOutputStream fos =new FileOutputStream("./resources2.properties");
		Properties pro=new Properties();
		Object val = pro.setProperty(key, value);
		pro.store(fos, "Done bro");
		return val;
	}

}
