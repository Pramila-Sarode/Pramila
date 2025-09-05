package DataProvider_DWS;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ExcelCode1 
{
	@Test
	 public void readExcel() throws EncryptedDocumentException, IOException
	 {
		 //create connection to excel file 
	      // FileInputStream fis = new FileInputStream("C:\\Users\\prami\\OneDrive\\Desktop\\Manual test cases\\EmailPassword.xlsx");
		   FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\EmailPassword.xlsx");
		 
		 //enter into particular excel file 
		 Workbook wb = WorkbookFactory.create(fis);
		 
		 //enter into particular shee 
		 Sheet sh = wb.getSheet("Login");
		 
		 //enter into particualr cell
		 for (int i = 0; i<10; i++ ) //  i = row
		 {
			 for(int j = 0 ; j<2 ; j++) // j = colomn
			 {
				 String data = sh.getRow(i).getCell(j).toString();
				 System.out.println(data);
			 }
		 }
		 
	 }
}