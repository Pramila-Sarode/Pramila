package DataProvider_DWS;

public class Assignment_OddEvenNos_DataDriven
{
	{

	    // ✅ Utility method to check prime numbers
	    public boolean isPrime(int num) {
	        if (num <= 1) return false;
	        for (int i = 2; i <= num / 2; i++) {
	            if (num % i == 0)
	                return false;
	        }
	        return true;
	    }
	    
	    @DataProvider(name = "excelData")
	    public Object[][] getExcelData() throws Encrypted DocumentException, IOException {
	        FileInputStream fis = new FileInputStream(Assignment_Odd&Even_PrimeNumbers.xlsx"); // Path to your Excel file
	        Workbook wb = WorkbookFactory.create(fis);
	        Sheet sheet = wb.getSheet("Sheet1");  // Sheet name

	        int rowCount = sheet.getPhysicalNumberOfRows();
	        int colCount = sheet.getRow(0).getLastCellNum();

	        Object[][] data = new Object[rowCount][colCount];

	        for (int i = 0; i < rowCount; i++) {
	            Row row = sheet.getRow(i);
	            for (int j = 0; j < colCount; j++) {
	                data[i][j] = (int) row.getCell(j).getNumericCellValue();
	            }
	            
	        }
	        wb.close();
	        return data;
	    }

	    // ✅ Test method to display prime numbers
	    @Test(dataProvider = "excelData")
	    public void displayPrimes(int num1, int num2) {
	        if (isPrime(num1)) {
	            System.out.println(num1 + " is Prime");
	        }
	        if (isPrime(num2)) {
	            System.out.println(num2 + " is Prime");
	        }
	    }
	}
	    
}
