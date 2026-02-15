package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import utils.WaitUtils;

public class CartPage {

    WebDriver driver;
    WaitUtils wait;

    // More reliable locator
    By placeOrderBtn = By.xpath("//*[contains(text(),'Place Order') or contains(text(),'PLACE ORDER')]");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        wait = new WaitUtils(driver);
    }

    public void validateCartPage() {

        try {
            // Validate URL first
            String currentUrl = driver.getCurrentUrl();
            System.out.println("🔍 Current URL: " + currentUrl);

            // Cart page usually contains viewcart
            Assert.assertTrue(currentUrl.contains("viewcart") || currentUrl.contains("cart"),
                    "❌ Not navigated to Cart page!");

            // Validate Place Order button
            boolean displayed = wait.waitForVisibility(placeOrderBtn).isDisplayed();
            Assert.assertTrue(displayed, "❌ Place Order button not visible!");

            System.out.println("✅ Cart page displayed successfully!");

        } catch (Exception e) {
            System.out.println("❌ Cart Validation Failed: " + e.getMessage());
            Assert.fail();
        }
    }
}
