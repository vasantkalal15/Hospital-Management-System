package com.hms.generic;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.hms.doctor.pom.DashboardPage;
import com.hms.doctor.pom.LoginPage;

public class BaseClass {
	
	public static WebDriver driver;
	public FileLib fl=new FileLib();
	
	@BeforeTest
	public void openBrowser() throws IOException {
		
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		
		 String Url=fl.readPropertyData("url");
		
		driver.get(Url);
		
	}
	
	@BeforeMethod
	public void loginBrowser() throws IOException {
		
		LoginPage lp=new LoginPage(driver);
		 String userName=fl.readPropertyData("un");
		 String userPassword=fl.readPropertyData("pwd");
		 
		 lp.setLogin(userName, userPassword);
		
		
		
	}
	
	@AfterMethod
	public void logoutBrowser() {
		
		DashboardPage dbp=new DashboardPage(driver);
		dbp.setLogOut();
		
	}
	
	
	@AfterTest
	public void closeBrowser() {
		driver.quit();
		
	}

}
