package tests;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.CartPageTest;

public class CartSteps {

    CartPageTest cartPage;

    @When("user adds a product to the cart")
    public void userAddsProductToCart() {
        // hələlik boş saxla
    }

    @When("user opens the cart")
    public void userOpensCart() {
        // hələlik boş saxla
    }

    @Then("the product should be displayed")
    public void theProductShouldBeDisplayed() {
        Assert.assertTrue(cartPage.isProductDisplayed());
    }
}