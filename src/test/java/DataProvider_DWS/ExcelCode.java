package DataProvider_DWS;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ExcelCode 
{
 @Test
 public void readExcel() throws EncryptedDocumentException, IOException
 {
	 //create connection to excel file 
      // FileInputStream fis = new FileInputStream("C:\\Users\\prami\\OneDrive\\Desktop\\Manual test cases\\EmailPassword.xlsx"); //saving file to local drive
	     FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\EmailPassword.xlsx"); //saving file in project report. It is always recommended
	 
	 //enter into particular excel file 
	   Workbook wb = WorkbookFactory.create(fis);
	 //enter into particular shee 
	   Sheet sh = wb.getSheet("Login");
	 //enter into particualr cell
	   String email1= sh.getRow(0).getCell(0).toString();
	   String password1= sh.getRow(0).getCell(1).toString();
	   String email2= sh.getRow(1).getCell(0).toString();
	   String password2= sh.getRow(1).getCell(1).toString();
	   String email3= sh.getRow(2).getCell(0).toString();
	   String password3= sh.getRow(2).getCell(1).toString();
	   System.out.println("Email1 : "+email1);
	   System.out.println("Password1 : "+password1);
	   System.out.println("Email2 : "+email2);
	   System.out.println("Password2 : "+password2);
	   System.out.println("Email3 : "+email3);
	   System.out.println("Password3 : "+password3);
	   
	   //like this if 10 rows or 100 rows are there we can't write so many times, we cannot hard code it 
	
 }
 
}
