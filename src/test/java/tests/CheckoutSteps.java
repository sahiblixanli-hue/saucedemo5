package tests;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CheckoutSteps {

    @When("user clicks Checkout")
    public void userClicksCheckout() {
    }

    @When("user enters first name {string}")
    public void userEntersFirstName(String firstName) {
    }

    @When("user enters last name {string}")
    public void userEntersLastName(String lastName) {
    }

    @When("user enters zip code {string}")
    public void userEntersZipCode(String zipCode) {
    }

    @When("user clicks Continue")
    public void userClicksContinue() {
    }

    @Then("user should be on the Checkout Overview page")
    public void userShouldBeOnCheckoutOverviewPage() {
    }
}