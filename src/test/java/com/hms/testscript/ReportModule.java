package com.hms.testscript;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.hms.doctor.pom.DashboardPage;
import com.hms.doctor.pom.CreatedReport;
import com.hms.generic.BaseClass;

@Listeners(com.hms.generic.ListenersImplementation.class)

public class ReportModule extends BaseClass {

	@Test
	public void CreatedReport() throws InterruptedException {
		
		DashboardPage dp=new DashboardPage(driver);
		dp.setReportLink();
		
		CreatedReport cr=new CreatedReport(driver);
		cr.setAddReportBtn();Thread.sleep(2000);
		cr.setSelectTypes();Thread.sleep(2000);
		cr.setDescriptionTbx();Thread.sleep(2000);
		cr.setSelectDatePicker();Thread.sleep(2000);
		cr.setSelectCurrentDate();Thread.sleep(2000);
		cr.setOnClick();
		cr.setSelectPatientsID();Thread.sleep(2000);
		cr.setRepoDetailSubmitBtn();Thread.sleep(2000);
		cr.setCreateReportSuccess("Report Info Saved Successfuly");
		
	}
	
}
