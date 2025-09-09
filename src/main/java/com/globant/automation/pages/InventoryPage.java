package com.globant.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Random;

public class InventoryPage extends BasePage{

    @FindBy(css =".title")
    private WebElement title;

    @FindBy(css = ".inventory_item .btn_inventory")
    private List<WebElement> addToCartButtons;

    @FindBy(css = "a.shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(css = ".shopping_cart_badge")
    private WebElement cartBadge;

    public InventoryPage(WebDriver driver){
        super(driver);
    }

    public boolean isAt() {
        try {
            waitVisible(title);  // espera a que aparezca el elemento
            return textOf(title).equalsIgnoreCase("Products");
        } catch (Exception e) {
            return false;
        }
    }

    public InventoryPage addRandomProductToCart() {
        Random rand = new Random();
        WebElement randomProduct = addToCartButtons.get(rand.nextInt(addToCartButtons.size()));
        click(randomProduct);
        waitVisible(cartBadge);
        return this;
    }

    public InventoryPage addFirstProductToCart() {
        WebElement firstProduct = addToCartButtons.get(0);
        click(firstProduct);
        WebDriverWait customWait = new WebDriverWait(driver, 10);
        customWait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".shopping_cart_badge")));
        return this;
    }

    public boolean hasProductInCart() {
        try {
            return cartBadge.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public CartPage goToCart() {
        click(cartIcon);
        return new CartPage(driver);
    }
}
