package com.automationexercise.testcases;

import java.io.IOException;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.automationexercise.base.BaseClass;
import com.automationexercise.dataprovider.DataProviders;
import com.automationexercise.pageobjects.AccountCreationPage;
import com.automationexercise.pageobjects.IndexPage;
import com.automationexercise.pageobjects.LoginPage;
import com.automationexercise.utility.Log;

public class LoginPageTest extends BaseClass {

	 IndexPage indexPage;
	 LoginPage loginPage;
	 AccountCreationPage accountCreationPage;
	// HomePage homePage = new HomePage();
	//public static WebDriver driver;
	 
	 //public static void getTime() {
//	 LocalDateTime currTime =  LocalDateTime.now();
//	 DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH_mm_ss");
//	 String timestamp = currTime.format(formatter);
	 	 
	 
	    @BeforeMethod()
	    @Parameters("browser")
	    public void setup(@Optional("FireFox") String browser) throws IOException {
			
				launchApp(browser);	
				
		}
		
		@AfterMethod
		public void tearDown() {
			getDriver().quit();
		}
	
//	@Test
//	public void loginTest() {
//		
//		loginPage = LoginPag
//		
//	}
	
	@Test(priority = 1, dataProvider = "credentials", dataProviderClass = DataProviders.class)	
	public void TC_001_loginWithValidData(String uname, String pswd) throws InterruptedException {
		Log.startTestCase("LoginTest");
		indexPage = new IndexPage();
		Log.info("User Click on Login Button");
		 loginPage = indexPage.clickOnlogin();
		Log.info("User Enter Username and Password");
		// indexPage=loginPage.login(prop.getProperty("username"), prop.getProperty("password"));
		 indexPage=loginPage.login(uname , pswd);
		 Log.info("User Successfully Logged In");
		 
		Thread.sleep(5000);
		
	}
	
	@Test(priority = 2, dataProvider = "invalidCredentials", dataProviderClass = DataProviders.class)	
	public void TC_002_loginWithInvalidData(String invalUname , String invalPswd) throws InterruptedException {
		Log.startTestCase("LoginTest");

		indexPage = new IndexPage();
		Log.info("User Click on Login Button");
		loginPage = indexPage.clickOnlogin();
		Log.info("User Enter invalid Username and Password");

		//indexPage = loginPage.login(prop.getProperty("username1"), prop.getProperty("password1"));
		indexPage=loginPage.login(invalUname , invalPswd);
		loginPage.verifyErrorMessage();
		 Log.info("User Shouldnot able to log in");

		Thread.sleep(5000);
	}
	
	@Test(priority = 3, dataProvider = "credentials", dataProviderClass = DataProviders.class)	
	public void TC_003_logoutFunction(String uname, String pswd) throws InterruptedException {
		
		indexPage = new IndexPage();
		
		 loginPage = indexPage.clickOnlogin();
		
		 //indexPage=loginPage.login(prop.getProperty("username"), prop.getProperty("password"));
		 indexPage=loginPage.login(uname , pswd);

		 Thread.sleep(5000);
		 indexPage.clickOnLogOutBtn();
		 Thread.sleep(5000);
		 System.out.println("successfully Logout");	
		
	}
	
	@Test(priority = 4)
	public void TC_004_newUserCreation() throws Throwable {
		indexPage = new IndexPage();
		
		loginPage = indexPage.clickOnlogin();
		accountCreationPage =loginPage.newUserCreation(prop.getProperty("Name"), (prop.getProperty("Email")+BaseClass.getCurrTimeStamp()+"@gmail.com"));
		 Thread.sleep(5000);
		
	}

	
}
