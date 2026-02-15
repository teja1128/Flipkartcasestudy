package stepdefinitions;

import io.cucumber.java.en.*;

import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;
import pages.SearchResultsPage;

import utils.DriverFactory;
import utils.WindowUtils;

public class FlipkartSteps {

    HomePage home;
    SearchResultsPage results;
    ProductPage product;
    CartPage cart;

    
    @Given("user opens Flipkart website")
    public void user_opens_flipkart_website() {
        home = new HomePage(DriverFactory.getDriver());
        home.openFlipkart();
    }

    
    @When("user closes login popup")
    public void user_closes_login_popup() {
        home.closePopup();
    }

    
    @When("user searches for {string}")
    public void user_searches_for(String item) throws InterruptedException {

        home.searchProduct(item);

        // Wait 
        Thread.sleep(3000);

        results = new SearchResultsPage(DriverFactory.getDriver());
    }

    //  Sorting
    @When("user applies sorting Low to High")
    public void user_applies_sorting() throws InterruptedException {

        results.applyLowToHighSorting();

        Thread.sleep(2000);
    }

    // Product
    @When("user selects first product")
    public void user_selects_first_product() throws InterruptedException {

        results.selectFirstProduct();

        Thread.sleep(2000);
    }

    // Switch Window
    @When("user switches to new window")
    public void user_switches_window() throws InterruptedException {

        WindowUtils.switchToNewWindow(DriverFactory.getDriver());

        // Wait
        Thread.sleep(3000);

        product = new ProductPage(DriverFactory.getDriver());
    }

    //Add Product to Cart
    @When("user adds product to cart")
    public void user_adds_product_to_cart() throws InterruptedException {

        product.addToCart();

        // Wait for cart page navigation
        Thread.sleep(3000);

        cart = new CartPage(DriverFactory.getDriver());
    }

    // STEP 8: Validate Cart Page
    @Then("product should be visible in cart")
    public void product_should_be_visible_in_cart() throws InterruptedException {

        
        Thread.sleep(3000);

        cart.validateCartPage();
    }
}
