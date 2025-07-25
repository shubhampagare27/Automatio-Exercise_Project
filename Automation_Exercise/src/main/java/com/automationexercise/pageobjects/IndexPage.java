package com.automationexercise.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import com.automationexercise.base.BaseClass;

public class IndexPage extends BaseClass {

        //Actions act = new Actions(driver);
        
		@FindBy(xpath="//img[@src='/static/images/home/logo.png']")
		private WebElement logo;
		
		@FindBy(xpath = "//a[text()=' Signup / Login']")
		private WebElement loginBtn;		
		
		@FindBy(xpath= "//i[@class=\"fa fa-angle-left\"]")
		private WebElement prevBtn;
		
		@FindBy(xpath="// i[@class=\"fa fa-angle-right\"]")
		private WebElement nextBtn;
		
		@FindBy(xpath = "//a[@href='/logout']")
		private WebElement logoutBtn;
		
		@FindBy (xpath = "//li//a[text()=' Logged in as ']")
		private WebElement logInAs;
		
		@FindBy (xpath = "//li//a[text()=' Delete Account']")
		private WebElement deleteAccBtn;
		
		@FindBy (xpath = "//b[text()='Account Deleted!']")
		private WebElement accDeletedMsg;
		
		@FindBy (xpath = "//a[text()='Continue']")
		private WebElement continueBtn;
		
		@SuppressWarnings("static-access")
		public IndexPage() {
			
			//this.driver = driver;
			
			PageFactory.initElements(getDriver(), this);
		}
		
		public String getPageTitle() {
			String title = getDriver().getTitle();
			System.out.println(title);
			return title;
		}
		
		public boolean validateLogo() {
			return logo.isDisplayed();
		}
		
		public LoginPage clickOnlogin() {
			
			 loginBtn.click();
			 return new LoginPage();
		}
	
		public LoginPage clickOnLogOutBtn() {
			
			logoutBtn.click();
			return new LoginPage();
			
		}
		
		public IndexPage deleteAccount() {
			
			String actLogiName = logInAs.getText();
			System.out.println(actLogiName);
			String expLoginName = "Logged in as Shubham Pagare";
			
			//if(actLogiName.equals(expLoginName)) {
			Assert.assertEquals(actLogiName, expLoginName);	
				System.out.println(actLogiName+"sucssessfully logged in");
			//}
			
			deleteAccBtn.click();
			if(accDeletedMsg.isDisplayed()) {
				System.out.println(accDeletedMsg.getText());
				System.out.println("Account Successfully DELETED.....!");
			}
			
			continueBtn.click();
			
			return new IndexPage();
		}


}
