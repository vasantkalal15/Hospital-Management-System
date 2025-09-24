package com.hms.doctor.pom;



import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.Reporter;

public class AddAppoinment {
	WebDriver driver;
	
	@FindBy(xpath = "//span[text()='Appointment List']")
	private WebElement appointmentListLink;
	
	@FindBy(xpath = "//button[@class='btn btn-primary pull-right']")
	private WebElement addAppointmentBtn;
	
	@FindBy(xpath = "//input[@class='form-control datepicker']")
	private WebElement selectDatePicker;
	
	@FindBy(xpath = "//td[@class='active day']")
	private WebElement pickCurrentDate;
	
	@FindBy(xpath = "//input[@class='form-control timepicker']")
	private WebElement selectTimePicker;
	
	
	
	@FindBy(xpath = "//a[@data-action='incrementHour']")
	private WebElement incrementHrsBtn;
	
	@FindBy(xpath = "//a[@data-action='incrementMinute']")
	private WebElement incrementMinuteBtn;
	
	@FindBy(xpath = "//h3[text()='Add Appointment']")
	private WebElement onClick;
	
	@FindBy(xpath = "//span[text()='Select Patient']")
	private WebElement selectDropDownOption;
	
	@FindBy(xpath = "//span[@class='select2-match']")
	//div[@id='select2-drop']//input[@class='select2-input']
	private WebElement searchPatient;
	
	@FindBy(xpath = "//input[@class='btn btn-success']")
	private WebElement appointmentSubmitBtn;
	
	@FindBy(xpath = "//div[text()='Appointment Info Saved Successfuly']")
	private WebElement addAppointmentSuccessful;
	
	public AddAppoinment(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
	
	public void setAppointmentListLink() {
		appointmentListLink.click();
	}
	
	public void setAddAppointmentButton() {
	
		addAppointmentBtn.click();;
	}
	
	public void setSelectDatePicker() {
		selectDatePicker.click();
	}
	
	public void setPickCurrentDate() {
		pickCurrentDate.click();
	}
	
	public void setTimePicker() {
		selectTimePicker.click();
	}
	
	public void getIncrementHrsBtn(int time) {
		for(int i=1;i<=time;i++) {
			incrementHrsBtn.click();
		}
	}
	
	public void getIncrementMinuteBtn(int time) {
		for(int i=1;i<=time;i++) {
			incrementMinuteBtn.click();
		}
	}
	
	public void setOnClick() {
		onClick.click();
	}
	
	public void setSelectDropDownOption() {
		
		selectDropDownOption.click();
		
	}
	
	public WebElement getSearchPatient() {
		return addAppointmentBtn;	
		
	}
	
	public void setAppointmentSubmitBtn() {
		appointmentSubmitBtn.click();
	}
	
	public void setAddAppointmentSuccessful(String expectedMsg) {
		
		String SuccessMsg=addAppointmentSuccessful.getText();
		Reporter.log(SuccessMsg,true);
		
		Assert.assertEquals(SuccessMsg, expectedMsg,"Appointment Info Not Saved Successfuly");
		
	}
	
}
