package PropertyGeneric;

import java.io.IOException;

import org.testng.annotations.Test;

public class runnerClass {
	@Test
	public void fetchProperyData() throws IOException {
		PropertyGeneric pgr= new PropertyGeneric();
		System.out.println(pgr.getData("name"));
		System.out.println(pgr.getData("age"));
		System.out.println(pgr.getData("city"));
	}

}
