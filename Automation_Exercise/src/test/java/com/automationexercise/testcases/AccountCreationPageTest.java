package com.automationexercise.testcases;

import java.io.IOException;
import java.util.HashMap;
import java.util.Random;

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

public class AccountCreationPageTest extends BaseClass {

	IndexPage indexPage;
	LoginPage loginPage;
	AccountCreationPage accountCreationPage;

//	 LocalDateTime currTime =  LocalDateTime.now();
//	 DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH_mm_ss");
//	 String timestamp = currTime.format(formatter);

	Random rand = new Random();
	int randomNum = rand.nextInt(9000) + 1000;

	@BeforeMethod()
	@Parameters("browser")
	public void setup(@Optional("FireFox") String browser) throws IOException {

		launchApp(browser);

	}

	@AfterMethod
	public void tearDown() {
		getDriver().quit();
	}

	@Test(dataProvider = "newAccountDetailsData", dataProviderClass = DataProviders.class)
	public void accountCreationTest(HashMap<String, String> hashMapVal) throws Throwable {

		indexPage = new IndexPage();
		loginPage = indexPage.clickOnlogin();
		accountCreationPage = loginPage.newUserCreation((hashMapVal.get("Name")), (hashMapVal.get("Email")));
		accountCreationPage.createAccount(hashMapVal.get("Gender"), hashMapVal.get("FirstName"),
				hashMapVal.get("LastName"), hashMapVal.get("Password"), hashMapVal.get("Day"), hashMapVal.get("Month"),
				hashMapVal.get("Year"), hashMapVal.get("Company"), hashMapVal.get("Address"), hashMapVal.get("Country"),
				hashMapVal.get("State"), hashMapVal.get("City"), hashMapVal.get("Zipcode"), hashMapVal.get("Mobile"));

		Thread.sleep(5000);

		System.out.println("accountCreationTest TC Passed");

	}

	@Test(priority = 2)
	public void newUserSubscription() throws Throwable {
		indexPage = new IndexPage();
		loginPage = indexPage.clickOnlogin();
		accountCreationPage = loginPage.newUserCreation(prop.getProperty("Name"),
				(prop.getProperty("Email") + BaseClass.getCurrTimeStamp() + "@gmail.com"));
		accountCreationPage.getSubscription(prop.getProperty("Email") + BaseClass.getCurrTimeStamp() + "@gmail.com");

		accountCreationPage.getSubscriptioSuccessMessage();

		System.out.println("newUserSubscription TC Passed");
	}

	@Test(priority = 3)
	public void deleteUserAccount() throws Throwable {
		indexPage = new IndexPage();
		loginPage = indexPage.clickOnlogin();
		accountCreationPage = loginPage.newUserCreation(prop.getProperty("Name"),
				(prop.getProperty("Email") + BaseClass.getCurrTimeStamp() + "1@gmail.com"));
		accountCreationPage.createAccount("Mr.", "randomNum", "31", "January", "1995", "Shubham", "Pagare", "Infosys",
				"nashik", "nashik", "Australia", "Maharashtra", "1111", "12233445567");
		// accountCreationPage.getSubscriptioSuccessMessage();
		indexPage.deleteAccount();

		System.out.println("deleteUserAccount TC Passed");

	}

}
