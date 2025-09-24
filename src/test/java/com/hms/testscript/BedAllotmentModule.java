package com.hms.testscript;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.hms.doctor.pom.AddBedAllotment;
import com.hms.doctor.pom.DashboardPage;
import com.hms.generic.BaseClass;

@Listeners(com.hms.generic.ListenersImplementation.class)

public class BedAllotmentModule  extends BaseClass{
	
	@Test
	public void addBedAllotment() throws InterruptedException {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		DashboardPage dp=new DashboardPage(driver);
		dp.setBedAllotmentLink();
		
		AddBedAllotment abd=new AddBedAllotment(driver);
		abd.AddBedAllotmentBtn();
		abd.OnClick();
		
		//abd.getSelectBedNumber()
		abd.SelectBedNumber();Thread.sleep(2000);
		
		abd.SelectPatientID();Thread.sleep(2000);
		abd.OnClick();
		
		abd.SelectDropDownAllotDate();Thread.sleep(2000);
		
		abd.SelectBedAllotDate();Thread.sleep(2000);
		abd.OnClick();
		
		abd.SelectDropDownDischargeDate();Thread.sleep(2000);
		
		abd.ChangeMonthLink();Thread.sleep(2000);
		
		abd.SelectNewMonth();Thread.sleep(2000);
		
		abd.SelectBedDischargeDate();Thread.sleep(2000);
		abd.OnClick();
		
		abd.SubmitBedAllotmentDetail();Thread.sleep(2000);
		
		abd.BedAllotmentSuccMeg("Bed Allotment Info Saved Successfuly");
	}

}
