package com.hms.doctor.pom;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DeleteAppointmentRequest {
	
	private WebDriver driver;
	
	@FindBy(xpath = "(//a[@onclick='return checkDelete();'])[1]")
	private WebElement deleteAppointmentRequest;
	
	
	public DeleteAppointmentRequest(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}
	
	public void setDeleteAppointmentRequest() {
		deleteAppointmentRequest.click();
	}
	
	public void  acceptDeleteAlert() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.alertIsPresent());
		Alert alert=driver.switchTo().alert();
		alert.accept();
	}

}


//delete(//a[@onclick="return checkDelete();"])[2]