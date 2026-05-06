package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.Test;

public class DashboardPage extends BasePage {
	public DashboardPage(WebDriver driver) {
		super();
	}
	@FindBy(xpath="\"//span[normalize-space()='Dashboard']\"")
	public WebElement dashboard;
	 
	public String gethompagetext() {
		return dashboard.getText();
	}
}
