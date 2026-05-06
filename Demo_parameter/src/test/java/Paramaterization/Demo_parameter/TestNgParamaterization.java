package Paramaterization.Demo_parameter;


import org.testng.annotations.Test;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.time.Duration;

public class TestNgParamaterization {

    WebDriver driver;
    WebDriverWait wait;

    
    @Parameters({"browser" , "url"})
    @BeforeMethod
    public void beforeTest(String browser, String url) {
    	
    	switch(browser) {
    		
    	case "firefox":
    		driver = new FirefoxDriver();
    		break;
    	case "chrome":
    		driver = new EdgeDriver();
    		break;
    	
    	}

       
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.get(url);
    }

    @Parameters({"email", "password"})
    @Test(priority = 1)
    public void validation(String email, String password) {

        driver.findElement(By.id("login2")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername"))).sendKeys(email);
        driver.findElement(By.id("loginpassword")).sendKeys(password);

        driver.findElement(By.xpath("//button[text()='Log in']")).click();
    }

 
    
    @Parameters({"wemail", "cpassword"})
    @Test(priority = 2, expectedExceptions = {java.lang.Exception.class}, groups = {"reggresion"})
    public void invalid_with_username(String emails, String password) throws Exception {

        driver.findElement(By.id("login2")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername"))).sendKeys(emails);
        driver.findElement(By.id("loginpassword")).sendKeys(password);

        driver.findElement(By.xpath("//button[text()='Log in']")).click();

        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        System.out.println(alert.getText());
        alert.accept();
        throw new Exception();
    }

    @Parameters({"cemail", "wpassword"})
    @Test(priority = 3, dependsOnMethods = "invalid_with_username", alwaysRun = true, groups = {"reggresion"})
    public void invalid_with_prass(String emails, String password) {

        driver.findElement(By.id("login2")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername"))).sendKeys(emails);
        driver.findElement(By.id("loginpassword")).sendKeys(password);

        driver.findElement(By.xpath("//button[text()='Log in']")).click();

        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        System.out.println(alert.getText());
        alert.accept();
    }



    @AfterMethod
    public void afterTest() {
        driver.quit();
    }
}