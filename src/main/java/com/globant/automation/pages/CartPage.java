package com.globant.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage{

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(css = ".cart_item")
    private WebElement cartItem;

    public CartPage(WebDriver driver){
        super(driver);
    }

    public boolean isAt() {
        waitVisible(cartItem);
        return cartItem.isDisplayed();
    }

    public CheckoutPage clickCheckout(){
        waitVisible(checkoutButton);
        click(checkoutButton);
        return new CheckoutPage(driver);
    }
}
