package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.Test;

public class LoginPage extends BasePage{
	public LoginPage (WebDriver driver) {
		super();
	}
	
	@FindBy(xpath = "//input[@placeholder='Username']")
	public WebElement username;
	@FindBy(xpath="//input[@placeholder='Password']")
	public WebElement password;
	@FindBy(xpath="//h5[@class='oxd-text oxd-text--h5 orangehrm-login-title']")
	public WebElement titletext;
	@FindBy(xpath="//button[@type='submit']")
	public WebElement login;

	
	public void setUserName(String strusername) {
		username.sendKeys(strusername);
	}
	public void setpassword(String strpassword) {
		password.sendKeys(strpassword);
	}
	public void clicklogin() {
		login.click();
	}
	public String gettitle() {
		return titletext.getText();
	}
	
	public void login(String strusername,String strpassword) {
		this.setUserName(strusername);
		this.setpassword(strpassword);
		this.clicklogin();
	}
}
