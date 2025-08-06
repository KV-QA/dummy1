package SeleniumConcept;



import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

	public class DataDriverFrameworkConcept {

	    public static void main(String[] args) throws IOException {
	        
	        String filePath = "C:\\\\Users\\\\USER\\\\OneDrive\\\\Documents\\\\excel code.xlsx";
	        
	        FileInputStream fis = new FileInputStream(new File(filePath));
	        
	       
	        Workbook workbook = new XSSFWorkbook(fis);
	        
	        
	        Sheet sheet = workbook.getSheetAt(1);

	        
	        Row row = sheet.createRow(sheet.getPhysicalNumberOfRows()); 
	        Cell cell = row.createCell(0);
	        cell.setCellValue("John"); 
	       
	        fis.close();
	        
	        System.out.println("Data written to Excel successfully!");
	    }
	}
