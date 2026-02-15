package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.WaitUtils;

public class SearchResultsPage {

    WebDriver driver;
    WaitUtils wait;

    By sortLowToHigh = By.xpath("//div[text()='Price -- Low to High']");
    By firstProduct = By.xpath("(//a[contains(@href,'/p/')])[1]");

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
        wait = new WaitUtils(driver);
    }

    public void applyLowToHighSorting() {
        wait.waitForClick(sortLowToHigh).click();
        System.out.println("✅ Sorting applied Low to High");
    }

    public void selectFirstProduct() {
        wait.waitForClick(firstProduct).click();
        System.out.println("✅ First product selected");
    }
}
