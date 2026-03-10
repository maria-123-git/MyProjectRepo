package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import constants.Constant;

public class ExcelUtilities {
	static FileInputStream f; //To read the input details from a file.It is an in build class
	static XSSFWorkbook wb; //To read the details from a work book.
	static XSSFSheet   sh; //To read the details from a sheet.
	
	public static String getStringData(int a,int b,String sheet) throws IOException  
	{
		f=new FileInputStream(Constant.TESTDATAFILE);
		wb= new XSSFWorkbook(f);
		sh=wb.getSheet(sheet);
		XSSFRow r =sh.getRow(a);
		XSSFCell c = r.getCell(b);
		return c.getStringCellValue();
	}
	
	//getNumericCellValue()-To get the numbers(double) from the cell
	public static String getIntData(int a,int b,String sheet) throws IOException
	{
		f= new FileInputStream(Constant.TESTDATAFILE);
		wb= new XSSFWorkbook(f);
		sh=wb.getSheet(sheet);
		XSSFRow r = sh.getRow(a);
		XSSFCell c = r.getCell(b);
		int value=(int)c.getNumericCellValue(); //Type casting
		return String.valueOf(value); //To convert int to String
	}

}
