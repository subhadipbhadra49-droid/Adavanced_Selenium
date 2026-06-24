package PropertyGeneric;

import java.io.IOException;

import org.testng.annotations.Test;

public class runnerForWritngDataInPropertyUsingGeneric {
	@Test
		public void writePrpertyData() throws IOException {
		writingDataInPropertyFileUsingGeneric gen=new writingDataInPropertyFileUsingGeneric();
		gen.writeUsingGeneric("age", "24");
//		gen.writeUsingGeneric("age", "24");
		}
}
