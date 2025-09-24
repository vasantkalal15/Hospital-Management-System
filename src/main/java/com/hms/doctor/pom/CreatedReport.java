package com.hms.doctor.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.Reporter;

public class CreatedReport {
	
	@FindBy(xpath = "//button[@class='btn btn-primary pull-right']")
	private WebElement addReportBtn;
	
	@FindBy(xpath = "//select[@name='type']")
	private WebElement selectTypes;
	
	@FindBy(id = "field-ta")
	private WebElement descriptionTbx;
	
	@FindBy(id = "field-1")
	private WebElement selectDatePicker;
	
	@FindBy(xpath = "//h3[text()='Add Report']")
	private WebElement onClick;
	
	@FindBy(xpath = "//td[@class='active day']")
	private WebElement selectCurrentDate;
	
	@FindBy(xpath = "//select[@name='patient_id']")
	private WebElement selectPatient;
	
	@FindBy(xpath = "//input[@class='btn btn-success']")
	private WebElement repoDetailSubmitBtn;
	
	@FindBy(xpath = "//div[text()='Report Info Saved Successfuly']")
	private WebElement createReportSuccess;
	
	public CreatedReport(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
		
	}
	
	
	
	
	public void setAddReportBtn() {
		addReportBtn.click();
	}
	
	public void setSelectTypes() {
		Select s=new Select(selectTypes);
		s.selectByIndex(2);
	}
	
	public void setDescriptionTbx() {
		descriptionTbx.sendKeys("sbjash xjbasbh bsachjsc jhbsacvhja ncbhavc");
	}
	
	public void setSelectDatePicker() {
		selectDatePicker.click();
	}
	
	public void setSelectCurrentDate() {
		selectCurrentDate.click();
	}
	
	public void setOnClick() {
		onClick.click();
	}
	
	public void setSelectPatientsID() {
		Select s=new Select(selectPatient);
		s.selectByVisibleText("soni");
	}
	
	public void setRepoDetailSubmitBtn() {
		repoDetailSubmitBtn.click();
	}
	
	public void setCreateReportSuccess(String expectedMsg) {
		String createReportMsg=createReportSuccess.getText();
		Reporter.log(createReportMsg,true);
		
		Assert.assertEquals(createReportMsg, expectedMsg,"Report Info Saved Is Not Successfuly");
	}

}
