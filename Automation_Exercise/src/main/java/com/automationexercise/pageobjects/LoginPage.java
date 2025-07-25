package com.automationexercise.pageobjects;

import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import com.automationexercise.actiondriver.ActionClass;
import com.automationexercise.base.BaseClass;

public class LoginPage extends BaseClass{
	
	
	
	//Action act = new Action();
	  
	@FindBy(xpath="//h2[text()='Login to your account']")
	private WebElement loginText;
	
	@FindBy(xpath="//input[@data-qa=\"login-email\"]")
	private WebElement loginEmail;
	
	@FindBy(xpath="//input[@data-qa=\"login-password\"]")
	private WebElement loginPass;
	
	@FindBy(xpath="//button[@data-qa=\"login-button\"]")
	private WebElement loginBtn;
	
	@FindBy(xpath="//p[contains(text(),'Your email or password is incorrect!')]")
	private WebElement errorMessage;
	
	@FindBy(xpath="//input[@type='text']")
	private WebElement nameForNewUser;
	
	@FindBy(xpath="//form[@action='/signup']//input[@type='email']")
	private WebElement emailForNewUser;
	
	@FindBy(xpath="//button[text()='Signup']")
	private WebElement signupBtn;
	
	
	
	public LoginPage() {
		
		//this.driver = driver;	
		
		PageFactory.initElements(getDriver(), this);
	}
	
	public void verifySignUpText() {
		
		String actText = loginText.getText();
		boolean textIsVisible = loginText.isDisplayed();
		
		Assert.assertTrue(textIsVisible, "Text is not visible....pls check");;
		String expText = "New User Signup!";
		
		Assert.assertEquals(actText, expText);
		
	}
	
	public IndexPage login(String l_email, String pswd) {
		
//		act.sendKeys(loginEmail, l_email);
//		act.sendKeys(loginPass, pswd);
	//	act.click(loginBtn);
		
		loginEmail.sendKeys(l_email);
		loginPass.sendKeys(pswd);
		loginBtn.click();
		
		return new IndexPage();
		
		
	}
	
	public void verifyErrorMessage() {
		
		String actMessage = errorMessage.getText();
		
		String expMessage = "Your email or password is incorrect!";
		
		Assert.assertEquals(actMessage, expMessage, "Error Message is Displayed");
		
		System.out.println(actMessage+" is Displayed");
		
	}
	
	public AccountCreationPage newUserCreation(String newName, String newEmail) throws Throwable{
		
		 if (newName != null && !newName.trim().isEmpty()) {
		        nameForNewUser.sendKeys(newName);
		    } else {
		        throw new IllegalArgumentException("New name is null or empty.");
		    }

		    if (newEmail != null && !newEmail.trim().isEmpty()) {
		        emailForNewUser.sendKeys(newEmail);
		    } else {
		        throw new IllegalArgumentException("New email is null or empty.");
		    }
		    
		    System.out.println("newName: " + newName);
		    System.out.println("newEmail: " + newEmail);
		signupBtn.click();
		
		return new AccountCreationPage();
		
		
	}



}
