package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import java.time.Duration;

import pages.LoginPage;

public class LoginTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("http://localhost:5173/login");
    }

    @Test
    public void verifyLoginFormElements() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterEmail("test@gmail.com");
        loginPage.enterPassword("test123");
        
        System.out.println("Before clicking: " + driver.getCurrentUrl());
        
        loginPage.clickLogin();

      WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

      wait.until(ExpectedConditions.urlContains("dashboard"));

//        Thread.sleep(3000);

        System.out.println("Current URL: " + driver.getCurrentUrl());
    }

    @AfterMethod
    public void Shutdown() {
        driver.quit();
    }
}