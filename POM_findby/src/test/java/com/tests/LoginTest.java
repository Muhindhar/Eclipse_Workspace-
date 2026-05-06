package com.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.pages.LoginPage;
public class LoginTest<objlogin> extends BaseTest {
	objlogin Login;
	objlogin DashboardTest;
  @Test
  public void logintest() {
	  objlogin = new LoginPage(driver);
	  String logintit = objLogin.gettitle();
	  Assert.assertTrue(logintit.contains("Login"));
  }
}
