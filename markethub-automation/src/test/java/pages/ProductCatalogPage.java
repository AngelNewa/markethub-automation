package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class ProductCatalogPage {

    WebDriver driver;

    // Locator
    By productCard = By.xpath("//a[@class='card product-card']");

    // Constructor
    public ProductCatalogPage(WebDriver driver) {
        this.driver = driver;
    }

    // Check if product is displayed
    public boolean isProductDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement product = wait.until(
            ExpectedConditions.visibilityOfElementLocated(productCard)
        );

        return product.isDisplayed();
    }

    // Click product
    public void clickProduct() {
        WebElement product = driver.findElement(productCard);

        new Actions(driver)
            .moveToElement(product)
            .click()
            .perform();
    }
}