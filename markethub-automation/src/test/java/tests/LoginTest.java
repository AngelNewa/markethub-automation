package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class LoginTest {

    @Test
//    public void verifyLoginPageLoads() {
//
//        WebDriver driver = new ChromeDriver();
//
//        driver.get("http://localhost:5173/login");
//
//        System.out.println("Page title: " + driver.getTitle());
//
//        System.out.println("Current URL: " + driver.getCurrentUrl());
//
//        System.out.println("Page loaded: " + driver.getTitle().equals("MarketHub"));
//        driver.quit();
//    
//        
//        WebElement email = driver.findElement(
//        	    By.xpath("//input[@placeholder='you@example.com']")
//        	);
//
//        	System.out.println("Email field displayed: " + email.isDisplayed());
//    }
//    
    
    public void verifyLoginFormElements() {

        WebDriver driver = new ChromeDriver();

        driver.get("http://localhost:5173/login");

        WebElement email = driver.findElement(
            By.xpath("//input[@placeholder='you@example.com']")
        );

        WebElement password = driver.findElement(
            By.xpath("//input[@placeholder='Enter your password']")
        );

        WebElement loginButton = driver.findElement(
            By.xpath("//button[@type='submit']")
        );

        email.sendKeys("test@gmail.com");
        password.sendKeys("test123");

        loginButton.click();

        //        Waits for 10 seconds after login
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.urlContains("dashboard"));

        System.out.println("Current URL: " + driver.getCurrentUrl());

        driver.quit();
    }
   
}