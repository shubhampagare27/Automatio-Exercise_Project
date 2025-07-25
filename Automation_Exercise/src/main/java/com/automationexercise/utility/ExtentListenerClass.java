package com.automationexercise.utility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
//import org.testng.ITestResult;
import org.testng.ITestResult;
import com.automationexercise.utility.ExtentManager;
import com.automationexercise.actiondriver.ActionClass;
import com.automationexercise.base.BaseClass;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

public class ExtentListenerClass extends ExtentManager implements ITestListener{

	ActionClass actionClass = new ActionClass();
	//WebDriver driver = null;
	@Override
	public void onTestStart(ITestResult result) {
		test = extent.createTest(result.getName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		if(result.getStatus() == ITestResult.SUCCESS) {
			
			test.log(Status.PASS, "Pass Test  Case is :" +result.getName());
		}
	}

	@Override
	public void onTestFailure(ITestResult result) {
		if(result.getStatus()==ITestResult.FAILURE) {
			
			
				// Log test failure name and exception
				test.log(Status.FAIL, MarkupHelper.createLabel(result.getName() + "- Test Case Failed", ExtentColor.RED));
			
			test.log(Status.FAIL, MarkupHelper.createLabel(result.getThrowable().toString()+ "- Test Case is Failed", ExtentColor.RED));
			
			try {
			// Capture screenshot path
			String imgPath = actionClass.screenShot(BaseClass.getDriver(), result.getName());
			
			   // Attach screenshot to report
			test.fail("ScreenShot of Failed TC is Attached :", MediaEntityBuilder.createScreenCaptureFromPath(imgPath).build());
			
			}catch (Exception e) {
			    e.printStackTrace();
			    test.warning("Failed to capture screenshot due to: " + e.getMessage());
			}
		}

	}

	@Override
	public void onTestSkipped(ITestResult result) {
		if(result.getStatus() == ITestResult.SKIP) {
			test.log(Status.SKIP,"Skipped Test Case is :"+ result.getName());
		}
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onStart(context);
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onFinish(context);
	}

	
	

}
