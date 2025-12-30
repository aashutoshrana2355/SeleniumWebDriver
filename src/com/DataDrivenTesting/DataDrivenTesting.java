package com.DataDrivenTesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import library.Reusability;
import utility.Helper;

public class DataDrivenTesting {

	public WebDriver driver;
	@Test (dataProvider ="EasyCalculation")
	public void Browser(String UserName, String Password) throws Exception {
		driver =Helper.startBrowser("Chrome");
		driver.get("https://www.login.hiox.com/login?referrer=easycalculation.com");
		Reusability.capturedScreenShot(driver, "Step1. Login To EasyCalculation Application");
		
		driver.findElement(By.id("log_email")).sendKeys(UserName);
		driver.findElement(By.id("log_password")).sendKeys(Password);
		driver.findElement(By.xpath("//input[@name='log_submit']")).click();
		Reusability.capturedScreenShot(driver, "Steps2. Logout of the Application");
	}
	@DataProvider(name="EasyCalculation")
	public Object[][] passData(){
		Object[][] data=new Object[3][2];
		data[0][0]="9740673180";
		data[0][1]="raghubn";
		
		data[1][0]="9740673180";
		data[1][1]="raghubn@123";
		
		data[2][0]="raghubn2";
		data[2][1]="raghubn";
		
		return data;
	}
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
	
	
}