package com.automationexercise.pageobjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.automationexercise.base.BaseClass;

public class AccountCreationPage extends BaseClass {

	@FindBy (xpath = "//input[@id='id_gender1']")
	private WebElement titleMr;
	
	@FindBy (xpath = "//input[@id='id_gender2']")
	private WebElement titleMrs;
	
	@FindBy (xpath = "//input[@id='name']")
	private WebElement userName;
	
	@FindBy (xpath = "//input[@id='email']")
	private WebElement userEmail;
	
	@FindBy (xpath = "//input[@id='password']")
	private WebElement password;
	
	@FindBy (xpath = "//select[@id='days']")
	private WebElement dateDOB;
	
	@FindBy (xpath = "//select[@id='months']")
	private WebElement monthDOB;
	
	@FindBy (xpath = "//select[@id='years']")
	private WebElement yearDOB;
	
	@FindBy (xpath = "//label[text()='Sign up for our newsletter!']")
	private WebElement signUpCheckBox;
	
	@FindBy (id = "first_name")
	private WebElement firstName;
	
	@FindBy (id = "last_name")
	private WebElement lastName;
	
	@FindBy (id = "company")
	private WebElement company;
	
	@FindBy (id = "address1")
	private WebElement address1;
	
	@FindBy (id = "country")
	private WebElement countryDropDown;
	
	@FindBy (id = "city")
	private WebElement city;
	
	@FindBy (id = "state")
	private WebElement state;
	
	@FindBy (id = "zipcode")
	private WebElement zipcode;
	
	@FindBy (id = "mobile_number")
	private WebElement mobNumber;
	
	@FindBy (xpath = "//button[text()='Create Account']")
	private WebElement createAccBtn;
	
	@FindBy (xpath = "//b[text()='Account Created!']")
	private WebElement accCreateMsg;
	
	@FindBy (xpath = "//a[text()='Continue']")
	private WebElement continueBtn;
	
	@FindBy (id = "subscribe")
	private WebElement subscribBtn;
	
	@FindBy (xpath = "//div[@id='success-subscribe']//div[contains(text(),'successfully subscribed')]")
	private WebElement subSuceessMsg;
	
	@FindBy (id = "susbscribe_email")
	private WebElement subscriptionEmail;
	
	
	
	public AccountCreationPage() {
		
		//this.driver = driver;
		PageFactory.initElements(getDriver(), this);
	}

	public IndexPage createAccount(String gender, 
			String fName,
			String lName,
			String pwd,
			String day, 
			String month, 
			String year,
			String comPany,
			String add1,
			String country,
			String stateName,
			String cityName,
			String zipCode,
			String mobileNumber) throws InterruptedException {
		
		if(gender.equalsIgnoreCase("Mr.")) {
			titleMr.click();
		}else {
			titleMrs.click();
		}
		
//		String uName =  userName.getAttribute("value");
//		String expUserName = "Shubham Pagare";
//		
//		Assert.assertEquals(uName, expUserName, "User Name Matched");
//		
//		String uEmail = userEmail.getAttribute("value");
		firstName.sendKeys(fName);
		lastName.sendKeys(lName);
		password.sendKeys(pwd);
//		dateDOB.sendKeys(day);
//		monthDOB.sendKeys(month);
//		yearDOB.sendKeys(year);
		//countryDropDown.sendKeys(country);
		Select dayDropDown = new Select(dateDOB);
		dayDropDown.selectByValue(day);
		Select monthDropDown = new Select(monthDOB);
		monthDropDown.selectByValue(month);
		Select yearDropdown = new Select(yearDOB);
		yearDropdown.selectByValue(year);
		company.sendKeys(comPany);
		address1.sendKeys(add1);
		Select countryDropdown = new Select(countryDropDown);
		countryDropdown.selectByVisibleText(country);
		state.sendKeys(stateName);
		city.sendKeys(cityName);
		zipcode.sendKeys(zipCode);
		mobNumber.sendKeys(mobileNumber);
		
		
		
		yearDropdown.selectByValue(year);
		List <WebElement> countryOptions = countryDropdown.getOptions();
		
//		for(WebElement option : countryOptions) {
//			System.out.println(option.getText());
//			
////			if(option.equals("Australia")) {
////				option.click();
////			}
//		}
		
		Thread.sleep(5000);
		createAccBtn.click();
		
		Thread.sleep(5000);
		String actAccCreatMsg = accCreateMsg.getText();
		String expAccCretMsg = "ACCOUNT CREATED!";
		
		Assert.assertEquals(actAccCreatMsg, expAccCretMsg);
		
		
		
		continueBtn.click();
		
		Thread.sleep(5000);
		
		return new IndexPage();
		
		
	}
	
	public void getSubscription(String subEmail) throws InterruptedException { 
		
		subscriptionEmail.sendKeys(subEmail);
		Thread.sleep(5000);
		subscribBtn.click();
		Thread.sleep(5000);
	}
	
	public void getSubscriptioSuccessMessage() {
		
		 // Remove 'hide' class using JavaScript
		JavascriptExecutor js= (JavascriptExecutor)getDriver();
		js.executeScript("document.getElementById('success-subscribe').classList.remove('hide');");
			
		// Wait for the alert message to be visible
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        WebElement subSuccessMessage = wait.until(ExpectedConditions.visibilityOf(
             subSuceessMsg
        ));
		
		String actSuccessMsg = subSuccessMessage.getText();
		System.out.println(actSuccessMsg);
		
		String expSuccessMsg = "You have been successfully subscribed!";
		
		Assert.assertEquals(actSuccessMsg, expSuccessMsg);
		
		System.out.println("User Successfully Subscribed.....!");
	}
	
	
		
}
