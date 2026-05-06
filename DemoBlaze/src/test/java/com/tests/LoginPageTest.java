package com.tests;

import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.pages.DashboardPage;
import com.pages.LoginPage;
import com.utilities.Exceldata;

public class LoginPageTest extends BaseTest {

    @Test(dataProvider="testdata",dataProviderClass=Exceldata.class,priority=1)
    public void verifyLogin(String username,String password) {

        LoginPage l = new LoginPage(getDriver());
        l.login(username, password);

        DashboardPage p = new DashboardPage(getDriver());

        Assert.assertEquals(p.getText(), "Welcome Muhindhar");
    }
    
    @Test(dataProvider="Invalid",dataProviderClass=Exceldata.class,priority=2)
    public void InverifyLogin(String username,String password) {
    	LoginPage l = new LoginPage(getDriver());
    	l.login(username, password);
    	
    }
}