package com.hms.testscript;



import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.hms.doctor.pom.ApproveAppointmentRequest;
import com.hms.doctor.pom.DashboardPage;
import com.hms.doctor.pom.DeleteAppointmentRequest;
import com.hms.generic.BaseClass;

@Listeners(com.hms.generic.ListenersImplementation.class)

public class AppointmentModule  extends BaseClass{
	
	
	
	@Test
	public void approveAppointmentRequst() {
		
		DashboardPage dp=new DashboardPage(driver);
		dp.setAppointment();
		
		ApproveAppointmentRequest ar=new ApproveAppointmentRequest(driver);
		ar.getReqAppLink().click();
		ar.setReqApproveBtn();
		ar.setReqApprovedBtn();
		
	}
	
	@Test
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
