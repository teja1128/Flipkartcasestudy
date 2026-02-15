package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utils.WaitUtils;

public class ProductPage {

    WebDriver driver;
    WaitUtils wait;

    By addToCartBtn = By.xpath(
            "//button[contains(.,'ADD TO CART') or contains(.,'Add to cart')]"
    );

    By goToCartBtn = By.xpath(
            "//button[contains(.,'GO TO CART') or contains(.,'Go to cart')]"
    );

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        wait = new WaitUtils(driver);
    }

    public void addToCart() {

        try {
            // Wait for Add to Cart button
            WebElement button = wait.waitForVisibility(addToCartBtn);

            // Scroll into view
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView(true);", button);

            Thread.sleep(1000);

            // Click Add to Cart
            wait.waitForClick(addToCartBtn).click();
            System.out.println("✅ Clicked Add to Cart");

            Thread.sleep(2000);

            // Click Go To Cart if available
            if (driver.findElements(goToCartBtn).size() > 0) {
                wait.waitForClick(goToCartBtn).click();
                System.out.println("✅ Clicked Go To Cart");
            }

        } catch (Exception e) {
            System.out.println("❌ Add to Cart failed: " + e.getMessage());
        }
    }
}
