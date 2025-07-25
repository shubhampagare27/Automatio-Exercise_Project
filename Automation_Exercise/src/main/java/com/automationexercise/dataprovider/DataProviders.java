package com.automationexercise.dataprovider;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.DataProvider;

import com.automationexercise.utility.NewExcelLibrary;

public class DataProviders {

	NewExcelLibrary excel = new NewExcelLibrary();

	@DataProvider(name = "credentials")
	public Object[][] getCredentials() {

// total number of rows in the sheet called "Credentials"
		int rows = excel.getRowCount("credentials");

// total number of columns (headers/fields) in the "Credentials" sheet.
		int colNum = excel.getColumnCount("Credentials");

//Subtracts 1 to exclude the header row (row 0) from actual data rows.		
		int actRows = rows - 1;

//Creates a 2D object array to hold all the data (excluding headers).
//actRows is the number of test cases (rows of data).
//column is the number of fields (e.g., username, password).		
		Object[][] data = new Object[actRows][colNum];

//		Outer loop (i) iterates through each row of data (excluding the header).
//		i + 2 is used because: Excel rows are 1-indexed in this utility (rowNum - 1 internally),
//		and row 1 is header, so data starts from row 2.
//		Inner loop (j) goes through each column (e.g., username, password).
//		Fills the data[][] array with values from the Excel sheet using getCellData().

		for (int i = 0; i < actRows; i++) {
			for (int j = 0; j < colNum; j++) {

				data[i][j] = excel.getCellData("Credentials", j, i + 2);
			}
		}
		return data;
	}

	@DataProvider(name = "invalidCredentials")
	public Object[][] getInvalidCredentials() {

// total number of rows in the sheet called "Credentials"
		int rows = excel.getRowCount("invalidCredentials");

// total number of columns (headers/fields) in the "Credentials" sheet.
		int colNum = excel.getColumnCount("InvalidCredentials");

//Subtracts 1 to exclude the header row (row 0) from actual data rows.		
		int actRows = rows - 1;

//Creates a 2D object array to hold all the data (excluding headers).
//actRows is the number of test cases (rows of data).
//column is the number of fields (e.g., username, password).		
		Object[][] data = new Object[actRows][colNum];

//		Outer loop (i) iterates through each row of data (excluding the header).
//		i + 2 is used because: Excel rows are 1-indexed in this utility (rowNum - 1 internally),
//		and row 1 is header, so data starts from row 2.
//		Inner loop (j) goes through each column (e.g., username, password).
//		Fills the data[][] array with values from the Excel sheet using getCellData().

		for (int i = 0; i < actRows; i++) {
			for (int j = 0; j < colNum; j++) {

				data[i][j] = excel.getCellData("InvalidCredentials", j, i + 2);
			}
		}
		return data;
	}
	@DataProvider(name = "email")
	public Object[][] getEmail() {
		// Totals rows count
		int rows = excel.getRowCount("Email");
		// Total Columns
		int column = excel.getColumnCount("Email");
		int actRows = rows - 1;

		Object[][] data = new Object[actRows][column];

		for (int i = 0; i < actRows; i++) {
			for (int j = 0; j < column; j++) {
				data[i][j] = excel.getCellData("Email", j, i + 2);
			}
		}
		return data;
	}

//	This method:
//  Reads all rows from the AccountCreationData Excel sheet (except the header).
//
//  Converts each row into a Map<String, String> (a key-value pair where the key is the column header, and the value is the actual cell data for that row).
//
//	Wraps each Map inside a 2D Object[][] array.
//
//	Returns this array to be used in a TestNG test method.	

	@DataProvider(name = "newAccountDetailsData")
	public Object[][] accountCreation() {

		// Totals rows count
		int rows = excel.getRowCount("AccountCreationData");
		// Total Columns
		int column = excel.getColumnCount("AccountCreationData");
		// Subtracts 1 to exclude the header row — this is the count of actual data
		// rows.
		int actRows = rows - 1;

//		Creates a 2D Object array to store data:
//		Each row (data[i]) holds one test case.
//		The single column ([1]) holds a Map<String, String>.

		Object[][] data = new Object[actRows][1];

//For each data row in the sheet, create a new HashMap to store key-value pairs.
		for (int i = 0; i < actRows; i++) {
			HashMap<String, String> hashMap = new HashMap<String, String>();

//			Iterates over all columns.
//			Uses the header row (row 1) to get the keys.
//			Gets the corresponding value from row i + 2 (actual data starts at row 2 in Excel).			
			
			for (int j = 0; j < column; j++) {
				hashMap.put(excel.getCellData("AccountCreationData", j, 1), // Key: column header
						excel.getCellData("AccountCreationData", j, i + 2)); // Value: cell data in current row
			
				 // Defensive null check and string conversion
	            //hashMap.put(String, String == null ? "" : String.trim());
			
			}
	// Stores the entire Map into the data[i][0] slot.		
			data[i][0] = hashMap;
		}
		return data;
	}
	
//	✅ Example Output of Object[][] data
//	If your Excel looks like this:

//	FirstName	LastName	Email	     Password
//	John	     Doe	john@email.com	 12345
//	Alice	   Smith	alice@email.com	 abcde

//	You’ll get this:
//	data[0][0] = {FirstName=John, LastName=Doe, Email=john@email.com, Password=12345}
//	data[1][0] = {FirstName=Alice, LastName=Smith, Email=alice@email.com, Password=abcde}

	//	🔧 How You Use This in a Test Method

//	@Test(dataProvider = "newAcountDetailsData", dataProviderClass = DataProviders.class)
//	public void createAccountTest(Map<String, String> accountData) {
//	    String firstName = accountData.get("FirstName");
//	    String email = accountData.get("Email");
//	    // continue using other fields...
//	}





}
