package com.basic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SimpleTest {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("http://106.51.75.38:9017/");
		
		// doctor@doc.com
		driver.findElement(By.id("email")).sendKeys("doctor@doc.com");
		
		//Rekha@098
		driver.findElement(By.id("password")).sendKeys("Rekha@098");
		driver.findElement(By.xpath("//button")).click();
		
		driver.findElement(By.xpath("//span[text()='Appointment']")).click();Thread.sleep(2000);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='Requested Appointments']")).click();Thread.sleep(2000);
		
		
		driver.findElement(By.xpath("//a[contains(@href, 'login/logout')]")).click();
		
		
		Thread.sleep(2000);
		
		driver.quit();
	}

}
