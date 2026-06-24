package AdvanceSelenium;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class GenericUtility {
	FileInputStream fis;
	XSSFWorkbook book;
	XSSFSheet sheet;
	XSSFRow row;
	XSSFCell cell;
	String ExcelPath;
	public GenericUtility(String ExcelPath) {
		this.ExcelPath=ExcelPath;
	}
	//get row count
	public int getRowCount(String sheetName) throws IOException {
		fis= new FileInputStream(ExcelPath);
		book= new XSSFWorkbook(fis);
		sheet= book.getSheet(sheetName);
		int lastRow=sheet.getLastRowNum();
		book.close();
		fis.close();
		return lastRow;
	}
	//get cell count
	public int getCellCount(String sheetName,int rowCount) throws IOException {
		fis= new FileInputStream(ExcelPath);
		book= new XSSFWorkbook(fis);
		sheet= book.getSheet(sheetName);
		row=sheet.getRow(rowCount);
		int lastCell=row.getLastCellNum();
		book.close();
		fis.close();
		return lastCell;
	}
	//read the data
	public String readData(String sheetName,int rowCount,int cellCount) throws IOException {
		fis= new FileInputStream(ExcelPath);
		book= new XSSFWorkbook(fis);
		sheet= book.getSheet(sheetName);
		row=sheet.getRow(rowCount);
		cell=row.getCell(cellCount);
		String value=cell.getStringCellValue();
		book.close();
		fis.close();
		return value;
	}
	//write the data
	public void writeData(String sheetName,int rowCount,int cellCount,String value) throws IOException {
		fis= new FileInputStream(ExcelPath);
		book= new XSSFWorkbook(fis);
		sheet= book.getSheet(sheetName);
		if(sheet.equals(null)) {
			book.createSheet(sheetName);
		}
		row=sheet.getRow(rowCount);
		if(row.equals(null)) {
			sheet.createRow(rowCount);
		}
		cell=row.getCell(cellCount);
		if(cell.equals(null)) {
			row.createCell(cellCount);
		}
		cell.setCellValue(value);
		FileOutputStream fos=new FileOutputStream(ExcelPath);
		book.close();
		fis.close();
		fos.close();
	}
}
