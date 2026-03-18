package utilities;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.*;

public class ExcelUtils { 
	public static String getCellValue(String path, String SheetName, int r, int c) 
	{ 
		try { 
			FileInputStream fi = new FileInputStream(path); 
			XSSFWorkbook wb = new XSSFWorkbook(fi); //to get workbook 
			XSSFCell cell = wb.getSheet(SheetName).getRow(r).getCell(c); //to get cell details 
			if(cell.getCellType() == CellType.STRING) 
			{ 
				return cell.getStringCellValue(); 
			} else 
			{ 
				return cell.getRawValue(); 
			} 
		}catch(Exception e) 
			{ 
			return ""; 
			} 
		} 
	public static int getRowCount(String path, String SheetName) 
	{ 
		try { 
			FileInputStream fi = new FileInputStream(path); //read file 
			XSSFWorkbook wb = new XSSFWorkbook(fi); //to get workbook 
			return wb.getSheet(SheetName).getLastRowNum(); 
			} 
		catch(Exception e) 
		{ 
			return 0; 
		} 
		} 
	}