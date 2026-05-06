package com.tests;

import org.testng.annotations.Test;

import com.pages.LoginPage;

import junit.framework.Assert;
public class LoginTest extends BaseTest {
  @Test
  public void logintest() {
	  objLogin = new LoginPage(driver);
	  String logintit = objLogin.gettitle();
	  Assert.assertTrue(logintit.contains("Login"));
  }
}
