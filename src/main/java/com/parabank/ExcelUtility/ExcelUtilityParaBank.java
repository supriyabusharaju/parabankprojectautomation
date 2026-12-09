package com.parabank.ExcelUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


public class ExcelUtilityParaBank {
	//Method to read String  data from excel
	public String getDataFromExcel(String filepath,String sheet_name,int row_number,int cell_number) throws Throwable {
		FileInputStream fis = new FileInputStream(filepath);
		Workbook wb= WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet(sheet_name);
		Row r=sh.getRow(row_number);
	  Cell cel= r.getCell(cell_number);
	String value= cel.getStringCellValue();
	wb.close();
	return value;
	}
	//Method to read int  data from excel
		public int getIntDataFromExcel(String filepath,String sheet_name,int row_number,int cell_number) throws Throwable {
			FileInputStream fis = new FileInputStream(filepath);
			Workbook wb= WorkbookFactory.create(fis);
			Sheet sh=wb.getSheet(sheet_name);
			Row r=sh.getRow(row_number);
		  Cell cel= r.getCell(cell_number);
		int value= (int) cel.getNumericCellValue();
		wb.close();
		return value;
		}
	 //Method to get last row count
	public int getRowCount(String filepath,String sheet_name) throws Throwable {
		FileInputStream fis = new FileInputStream(filepath);
		Workbook wb= WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet(sheet_name);
		return sh.getLastRowNum();
	} 
	//Method to write data into the excel 
	public void writeDataIntoExcel(String filepath,String sheet_name,int row_num,int cell_num,String data) throws Throwable {
		FileInputStream fis = new FileInputStream(filepath);
		Workbook wb= WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet(sheet_name);
		Row r=sh.createRow(row_num);
		Cell cel=r.createCell(cell_num);
		cel.setCellValue(data);
		FileOutputStream fos = new FileOutputStream(filepath);
		wb.write(fos);
		wb.close();
	}
}



	
