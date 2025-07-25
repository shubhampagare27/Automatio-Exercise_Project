package com.automationexercise.base;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Properties;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import com.automationexercise.utility.ExtentManager;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	public static Properties prop;

	//public static WebDriver driver;
	 public static ThreadLocal<RemoteWebDriver> driver = new ThreadLocal<>();

	    public static WebDriver getDriver() {
	        return driver.get();
	    }

	    public static void setDriver(RemoteWebDriver driverInstance) {
	        driver.set(driverInstance);
	    }
	


	@BeforeSuite
	public void loadconfig() throws IOException {
		ExtentManager.setExtent();
		
		try {
			prop = new Properties();
			FileInputStream ip = new FileInputStream(
					System.getProperty("user.dir") + "\\Configuration\\config.properties");
			prop.load(ip);

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	//Use @BeforeMethod if each test should get a fresh browser, or @BeforeTest if one per class is enough.
	//@BeforeMethod
	//@Parameters("browser")
	public void launchApp( String browserName) throws IOException {
//		ChromeOptions options = new ChromeOptions();
//	    options.addArguments("--disable-gpu", "--no-sandbox", "--disable-dev-shm-usage");
//	    driver = new ChromeDriver(options);
		//WebDriverManager.chromedriver().setup();

		//String browserName1 = prop.getProperty("browser");

		if (browserName.equalsIgnoreCase("Chrome")) {
			WebDriverManager.chromedriver().setup();

			driver.set(new ChromeDriver());
		}
		if (browserName.equalsIgnoreCase("FireFox")) {
			WebDriverManager.firefoxdriver().setup();

			driver.set(new FirefoxDriver());
		}

		if (browserName.equalsIgnoreCase("IE")) {
			WebDriverManager.iedriver().setup();

			driver.set(new InternetExplorerDriver());
		}
		
	
		getDriver().manage().window().maximize();
		
		//driver.manage().deleteAllCookies();
		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
 
		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(Integer.parseInt(prop.getProperty("implicitWait"))));
		
		getDriver().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Integer.parseInt(prop.getProperty("pageLoadTimeOut"))));
		
		
		 try {
			 getDriver().get(prop.getProperty("url"));
		    } catch (TimeoutException e) {
		        System.err.println("Initial page load timed out. Retrying...");
		        getDriver().navigate().refresh();
		    }
		
		
	}
	
	public static String getCurrTimeStamp() {
		
		LocalDateTime currTime =  LocalDateTime.now();
		 DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH_mm_ss");
		 return  currTime.format(formatter);
		 
		
	}
	
	@AfterSuite
	public void  afterSuite() {
		
		ExtentManager.endReport();
	}
	

}
