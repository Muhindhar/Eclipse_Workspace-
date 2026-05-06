package com.tests;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;

public class BaseTest {
	WebDriverWait wait;
	
	public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	public static Logger log = LogManager.getLogger(BaseTest.class);
	public WebDriver getDriver() {
	    return driver.get();
	}
  @BeforeMethod
  public void beforeMethod() {
	  ChromeOptions opt = new ChromeOptions();
	  
	  driver.set(new ChromeDriver());
	  log.info("Driver initialised");
	  getDriver().manage().window().maximize();
	  getDriver().get("https://www.demoblaze.com/index.html");
	  wait = new WebDriverWait(getDriver(), Duration.ofSeconds(15));
	  log.info("Website launched");
  }
 
  @AfterMethod
  public void afterMethod() {
	  getDriver().quit();
	  log.info("Website closed");
  }

}
