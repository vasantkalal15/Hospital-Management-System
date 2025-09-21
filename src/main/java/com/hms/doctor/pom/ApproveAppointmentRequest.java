package com.hms.doctor.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ApproveAppointmentRequest {
	
	
	@FindBy(xpath = "//span[text()='Requested Appointments']")
	private WebElement reqAppLink;
	
	@FindBy(xpath = "(//a[@class='btn btn-default btn-sm btn-icon icon-left'])[1]")
	private WebElement reqApproveBtn;
	
	@FindBy(xpath = "//input[@class='btn btn-success']")
	private WebElement reqApprovedBtn;
	
	
	

	public ApproveAppointmentRequest(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}
	
	
	public WebElement getReqAppLink() {
		return reqAppLink;
	}
	
	public void setReqApproveBtn() {
		reqApproveBtn.click();
	}
	
	public void setReqApprovedBtn() {
		reqApprovedBtn.click();
	}
	
	
	
	//input[@class='btn btn-success']
	
	
	
	
	
//	(//a[@class='btn btn-default btn-sm btn-icon icon-left'])[1]
	
	//driver.findElement
	//(By.xpath("//span[text()='Requested Appointments']"))
	//.click();Thread.sleep(2000);
	

}
