package test.doximo;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class Sample {

	public static void main(String[] args) throws IOException {
		//File location
		File file=new File("C:\\Users\\dell\\eclipse-workspace\\MavenAug25Batch\\target\\datanew1.xlsx");

		//To read file
		FileInputStream finStream=new FileInputStream(file);
		
		//workbook
		Workbook w=new XSSFWorkbook(finStream);
		
		//To get sheet
		Sheet s = w.getSheet("data");
		int rowNo = s.getPhysicalNumberOfRows();
		System.out.println(rowNo);
		//to get row
		Row r = s.getRow(2);
		int cellNo = r.getPhysicalNumberOfCells();
		System.out.println(cellNo);
		//to get cell
		Cell c = r.getCell(1);
		
		System.out.println(c);
		
	}

}
