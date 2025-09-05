package DataProvider_DWS;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ExcelCode2 
{

	 @Test
	 public void readExcel() throws EncryptedDocumentException, IOException
	 {
		 //create connection to excel file 
	 //FileInputStream fis = new FileInputStream("C:\\Users\\prami\\OneDrive\\Desktop\\Manual test cases\\EmailPassword.xlsx");
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\EmailPassword.xlsx");
		 
		 //enter into particular excel file 
		 Workbook wb = WorkbookFactory.create(fis);
		 //enter into particular sheet
		 Sheet sh = wb.getSheet("Login");
		 
		 int row_size = sh.getPhysicalNumberOfRows(); // to get the row size
		 int column_size = sh.getRow(0).getPhysicalNumberOfCells(); // to get the column size
		 
		 //enter into particualr cell
		 System.out.println("row size: "+ row_size);
		 System.out.println("column size: "+ column_size);
		 
		 for (int i = 0;i<row_size; i++ )
		 {
			 for(int j = 0 ; j <column_size ; j++)
			 {
				 String data = sh.getRow(i).getCell(j).toString();
				 System.out.println(data);
			 }
		 }
		 
	 }

}
