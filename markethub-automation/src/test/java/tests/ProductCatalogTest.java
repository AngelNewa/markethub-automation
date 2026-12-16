
package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import pages.ProductCatalogPage;

public class ProductCatalogTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("http://localhost:5173");
    }

    @Test
    public void testProductCatalog() {

        ProductCatalogPage catalogPage = new ProductCatalogPage(driver);

        System.out.println("Product card displayed: " + catalogPage.isProductDisplayed());

        catalogPage.clickProduct();

        System.out.println("Product details URL: " + driver.getCurrentUrl());
    }  

    @AfterMethod
    public void Shutdown() {
        driver.quit();
    }
}
