package com.hms.doctor.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.Reporter;

public class AddBedAllotment {
	
	@FindBy(xpath = "//button[@class='btn btn-primary pull-right']")
	private WebElement addBedAllotmentBtn;
	
	@FindBy(xpath = "//select[@name='bed_id']")
	private WebElement selectBedNumber;
	
	@FindBy(xpath = "//h3[text()='Add Bed Allotment']")
	private WebElement onClick;
	
	@FindBy(xpath = "//select[@name='patient_id']")
	private WebElement selectPatientID;
	
	@FindBy(xpath = "//input[@name='allotment_timestamp']")
	private WebElement selectDropdownAllotDate;
	
	@FindBy(xpath = "//td[text()='22']")
	private WebElement selectBedAllotDate;
	
	@FindBy(xpath = "//input[@name='discharge_timestamp']")
	private WebElement selectDropdownDischargeDate;
	
	@FindBy(xpath = "//th[text()='September 2025']")
	private WebElement changeMonthLink;
	
	@FindBy(xpath = "//span[text()='Dec']")
	private WebElement selectNewMonth;
	
	@FindBy(xpath = "//td[text()='13']")
	private WebElement selectBedDischargeDate;
	
	@FindBy(xpath = "//input[@class='btn btn-success']")
	private WebElement submitBedAllotmentDetail;
	
	@FindBy(xpath = "//div[text()='Bed Allotment Info Saved Successfuly']")
	private WebElement bedAllotmentSuccessfullMsg;
	
	
	public AddBedAllotment(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
		
	}
	
	
	public void SelectBedNumber() {
		Select s=new Select(selectBedNumber);
		s.selectByIndex(2);
	}
	
	public void OnClick() {
		onClick.click();
	}
	
	public void SelectPatientID() {
		Select s=new Select(selectPatientID);
		s.selectByVisibleText("soni");
	}
	
	public void SelectDropDownAllotDate() {
		selectDropdownAllotDate.click();
	}
	
	public void SelectBedAllotDate() {
		selectBedAllotDate.click();
	}
	
	public void SelectDropDownDischargeDate() {
		selectDropdownDischargeDate.click();
	}
	
	public void ChangeMonthLink() {
		changeMonthLink.click();
	}
	
	public void SelectNewMonth() {
		selectNewMonth.click();
	}
	
	public void SelectBedDischargeDate() {
		selectBedDischargeDate.click();
	}
	
	public void SubmitBedAllotmentDetail() {
		submitBedAllotmentDetail.click();
	}
	
	public void AddBedAllotmentBtn() {
		addBedAllotmentBtn.click();
	}
	
	public void BedAllotmentSuccMeg(String expectedMsg) {
		String succMsg=bedAllotmentSuccessfullMsg.getText();
		Reporter.log(succMsg,true);
		
		Assert.assertEquals(succMsg, expectedMsg,"Bed Allotment Info Saved Successfuly is mismatch");
		
	}
	
	
	
	
	//select[@name='patient_id']

	

//	public WebElement getSelectBedNumber() {
//		return selectBedNumber;
//	}
	
//	public void SelectBedNumber() {
//		Select s=new Select(selectBedNumber);
//		s.selectByVisibleText("2 - icu");
//	}

}
