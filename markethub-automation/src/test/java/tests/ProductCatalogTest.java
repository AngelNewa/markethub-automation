
package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import java.time.Duration;

public class ProductCatalogTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("http://localhost:5173");
    }

    @Test
    public void testProductCatalog() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement productCard = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[@class='card product-card']")
            )
        );

        System.out.println("Product card displayed: " + productCard.isDisplayed());

        new Actions(driver)
            .moveToElement(productCard)
            .click()
            .perform();

        System.out.println("Product details URL: " + driver.getCurrentUrl());

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @AfterMethod
    public void Shutdown() {
        driver.quit();
    }
}
