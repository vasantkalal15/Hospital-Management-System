package com.hms.doctor.pom;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage {
	
	@FindBy(xpath = "//span[text()='Appointment']")
	private WebElement appointmentBtn;
	
	@FindBy(xpath = "//span[text()='Bed Allotment']")
	private WebElement bedAllotmentLink;
	
	@FindBy(xpath = "//span[text()='Report']")
	private WebElement reportLink;
	

	@FindBy(xpath = "//a[contains(@href,'login/logout')]")
	private WebElement logoutBtn;
	
	public DashboardPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
	
	public void setAppointment() {
		appointmentBtn.click();
	}
	
	public void setBedAllotmentLink() {
		bedAllotmentLink.click();
	}
	
	public void setReportLink() {
		reportLink.click();
	}
	
	public void setLogOut() {
		logoutBtn.click();
	}
	
	
	

}


//driver.findElement
//(By.xpath("//span[text()='Appointment']"))
//.click();Thread.sleep(2000);