package com.globant.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutCompletePage extends  BasePage{

    @FindBy(css = ".complete-header")
    private WebElement thankYouMessage;


    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }


    public boolean isOrderComplete() {
        waitVisible(thankYouMessage);
        return thankYouMessage.getText().equalsIgnoreCase("Gracias por tu compra :)");
    }
}
