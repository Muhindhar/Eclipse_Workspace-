package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    By check = By.id("nameofuser");

    public String getText() {
        return driver.findElement(check).getText();
    }
}