package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPageTest {

    private WebDriver driver;

    public void CartPage(WebDriver driver) {

        this.driver = driver;
    }

    private By productName = By.className("inventory_item_name");
    private By productPrice = By.className("inventory_item_price");
    private By quantity = By.className("cart_quantity");

    public String getProductName() {
        return driver.findElement(productName).getText();
    }

    public String getProductPrice() {
        return driver.findElement(productPrice).getText();
    }

    public String getQuantity() {
        return driver.findElement(quantity).getText();
    }

    public boolean isProductDisplayed() {

        return driver.findElement(productName).isDisplayed();
    }
}