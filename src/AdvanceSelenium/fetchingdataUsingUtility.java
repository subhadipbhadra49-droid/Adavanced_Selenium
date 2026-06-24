package AdvanceSelenium;

import java.io.IOException;

public class fetchingdataUsingUtility {
	public static void main(String[] args) throws IOException {
	String path="./Excel/Datadriven.xlsx";
	GenericUtility util= new GenericUtility(path);
	System.out.println(util.getRowCount("sheet1"));
	}
	

}
