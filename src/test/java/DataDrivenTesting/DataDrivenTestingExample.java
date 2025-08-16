package DataDrivenTesting;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class DataDrivenTestingExample {

	public static void main(String[] args) {
		XSSFWorkbook ExcelWBook = null;//To access WorkBook we have "XSSFWorkbook" class.
		XSSFSheet ExcelWSheet;//To access Sheet we have "XSSFSheet" class.

	//	XSSFCell Cell;//To access Cell we have "XSSFCell" class.
		//XSSFRow Row;//To access Row we have "XSSFRow" class.
		
		//create an Object of File CLass to OPen  file
		File excelFile =new File("C:\\Users\\Hp\\Desktop\\TestDataFile.xlsx");
		FileInputStream inputStream=null;
		//create an Object of FileInputStream to read data from file..
		try {
			inputStream =new FileInputStream(excelFile);
		}catch (FileNotFoundException e) 
		{
			e.printStackTrace();
		}
		//Excel->workbook->Sheet->row->cell
		//create Object of XSSFworkbook to handle xlsx file
		try {
		ExcelWBook =new XSSFWorkbook(inputStream);//to access workbookSheet
		}catch(IOException e1)
		{
			e1.printStackTrace();
		}
		ExcelWSheet = ExcelWBook.getSheetAt(0);
		//get Total Row Count
		int ttRows = ExcelWSheet.getLastRowNum() +1;
		//get Total NO.of cells Count
		int ttlCells =ExcelWSheet.getRow(0).getLastCellNum();
		
		//we use 2 for loops here to access rows and columns seperately ...
		for (int currentRow = 0; currentRow<ttRows; currentRow++)//loop for row
		{
			for(int currentCell =0; currentCell<ttlCells; currentCell++)//loop for column
			{
			System.out.print((ExcelWSheet.getRow(currentRow).getCell(currentCell).toString()));
			System.out.print("\t");//seperate using TAb
			}
		 System.out.println("\n");//addingNew line Here
	}
	try {
	ExcelWBook.close();
	}catch(IOException e)
	{
		e.printStackTrace();
	}
}
}
