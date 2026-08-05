package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class CheckOutTest{

    private WebDriver driver;

    public CheckOutTest(WebDriver driver) {

        this.driver = driver;
    }

    private By checkout = By.id("checkout");
    private By continueButton=By.id("continue");
    private By firstName = By.id("first-name");
    private By lastName = By.id("last-name");
    private By zipCode = By.id("postal-code");

    public void checkout() {
        driver.findElement(checkout).click();
    }
    public void enterFirstName(String name) {

        driver.findElement(firstName).sendKeys(name);
    }
    public void enterLastName(String name) {

        driver.findElement(lastName).sendKeys(name);
    }
    public void enterZipCode(String zip) {

        driver.findElement(zipCode).sendKeys(zip);
    }

    public void clickContinue(){
        driver.findElement(continueButton).click();
    }
}
