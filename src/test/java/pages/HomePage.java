package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

import utils.WaitUtils;

public class HomePage {

    WebDriver driver;
    WaitUtils wait;

    By popupCloseBtn = By.cssSelector("button._2KpZ6l._2doB4z");
    By searchBox = By.name("q");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        wait = new WaitUtils(driver);
    }

    public void openFlipkart() {
        driver.get("https://www.flipkart.com");
    }

    public void closePopup() {
        try {
            wait.waitForClick(popupCloseBtn).click();
            System.out.println("✅ Popup closed");
        } catch (Exception e) {
            System.out.println("⚠️ Popup not displayed");
        }
    }

    public void searchProduct(String product) {

        wait.waitForVisibility(searchBox).click();
        driver.findElement(searchBox).clear();

        driver.findElement(searchBox).sendKeys(product);
        driver.findElement(searchBox).sendKeys(Keys.ENTER);

        System.out.println("✅ Searching for: " + product);
    }
}
