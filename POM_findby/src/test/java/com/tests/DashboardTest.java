package com.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.pages.DashboardPage;
import com.pages.LoginPage;


public class DashboardTest extends BaseTest {
	
  @Test
  public void dashboard() {
	    objLogin = new LoginPage(driver);   
	    objLogin.login("Admin", "admin123");
	
	    objDashboardPage = new DashboardPage(driver); 
	  Assert.assertTrue(objDashboardPage.gethompagetext().contains("Dashboard"));
}
  
}
