package com.hms.doctor.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class LoginPage {
	
	@FindBy(id = "email")
	private WebElement unTx;
	
	@FindBy(id = "password")
	private WebElement pwdTx;
	
	@FindBy(xpath = "//button")
	private WebElement loginBtn;
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
	
	public void setLogin(String un,String pwd) {
		unTx.sendKeys(un);
		pwdTx.sendKeys(pwd);
		loginBtn.click();
		
	}

}
