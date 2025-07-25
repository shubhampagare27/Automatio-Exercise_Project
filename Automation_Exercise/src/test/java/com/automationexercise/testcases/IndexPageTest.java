package com.automationexercise.testcases;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.automationexercise.base.BaseClass;
import com.automationexercise.pageobjects.IndexPage;
import com.automationexercise.pageobjects.LoginPage;

public class IndexPageTest extends BaseClass{
	//public  static WebDriver driver;
	
	 IndexPage indexPage;
	 LoginPage loginPage;
	 
	 @BeforeMethod()
	    @Parameters("browser")
	    public void setup(@Optional("FireFox") String browser) throws IOException {
			
				launchApp(browser);	
				indexPage = new IndexPage();
		}
	
	@AfterMethod
	public void tearDown() {
		getDriver().quit();
	}
	
	@Test
	public void verifyLogo() {
		
		
		boolean result = indexPage.validateLogo();
		AssertJUnit.assertTrue(result);
	}
	
	@Test
	public void verifyTitle() {
		String actTitle = indexPage.getPageTitle();
		String expTitle = "Automation Exercise";
		Assert.assertEquals(actTitle, expTitle);
		System.out.println("-----Title  Matched-----");
	}
	
//	@Test
//	public void loginTest() throws InterruptedException {
//		
//		 indexPage.clickOnlogin();
//		 
//		 
//		 Thread.sleep(10000);
//	}

}
