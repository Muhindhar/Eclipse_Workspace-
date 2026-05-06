package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    By loginbtn = By.id("login2");
    By username = By.id("loginusername");
    By password = By.id("loginpassword");
    By clicklog = By.xpath("//button[text()='Log in']");
    By waitch = By.id("nameofuser");

    public void login(String name, String pass) {

        driver.findElement(loginbtn).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(username));

        driver.findElement(username).sendKeys(name);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(clicklog).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(waitch));
    }
}