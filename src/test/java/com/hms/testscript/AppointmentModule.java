package com.hms.testscript;



import java.awt.RenderingHints.Key;
import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.hms.doctor.pom.AddAppoinment;
import com.hms.doctor.pom.ApproveAppointmentRequest;
import com.hms.doctor.pom.DashboardPage;
import com.hms.doctor.pom.DeleteAppointmentRequest;
import com.hms.generic.BaseClass;


@Listeners(com.hms.generic.ListenersImplementation.class)

public class AppointmentModule  extends BaseClass{
	
	@Test
	public void addAppointment() throws InterruptedException {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		DashboardPage dp1= new DashboardPage(driver);
		dp1.setAppointment();
		
		AddAppoinment ap=new AddAppoinment(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		ap.setAppointmentListLink();Thread.sleep(2000);
		ap.setAddAppointmentButton();Thread.sleep(2000);
		ap.setSelectDatePicker();Thread.sleep(2000);
		ap.setPickCurrentDate();Thread.sleep(2000);
		ap.setOnClick();
		ap.setTimePicker();Thread.sleep(2000);
		ap.getIncrementHrsBtn(5);Thread.sleep(2000);
		ap.getIncrementMinuteBtn(5);Thread.sleep(2000);
		ap.setOnClick();Thread.sleep(2000);
		ap.setSelectDropDownOption();Thread.sleep(2000);
		
		ap.getSearchPatient().sendKeys("soni"+Keys.ENTER);Thread.sleep(2000);
		ap.setOnClick();Thread.sleep(2000);
		ap.setAppointmentSubmitBtn();Thread.sleep(2000);
		
		ap.setAddAppointmentSuccessful("Appointment Info Saved Successfuly");Thread.sleep(2000);
	}
	
	
	@Test(dependsOnMethods = "addAppointment")
	public void approveAppointmentRequst() {
		
		DashboardPage dp=new DashboardPage(driver);
		dp.setAppointment();
		
		ApproveAppointmentRequest ar=new ApproveAppointmentRequest(driver);
		ar.getReqAppLink().click();
		ar.setReqApproveBtn();
		ar.setReqApprovedBtn();
		
	}
	
	@Test(dependsOnMethods = "approveAppointmentRequst")
	public void deleteAppointmentRequst() {
		DashboardPage d=new DashboardPage(driver);
		d.setAppointment();
		
		ApproveAppointmentRequest a=new ApproveAppointmentRequest(driver);
		
		a.getReqAppLink().click();
		
		DeleteAppointmentRequest dar=new DeleteAppointmentRequest(driver);
		dar.setDeleteAppointmentRequest();
		
		dar.acceptDeleteAlert();
		
	}

}
