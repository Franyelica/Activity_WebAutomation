package com.globant.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends BasePage{

    @FindBy(id = "first-name")
    private WebElement firstNameInput;


    @FindBy(id = "last-name")
    private WebElement lastNameInput;


    @FindBy(id = "postal-code")
    private WebElement postalCodeInput;


    @FindBy(id = "continue")
    private WebElement continueButton;


    @FindBy(id = "finish")
    private WebElement finishButton;


    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public CheckoutPage fillInformation(String first, String last, String postal) {
        type(firstNameInput, first);
        type(lastNameInput, last);
        type(postalCodeInput, postal);
        click(continueButton);
        return this;
    }

    public CheckoutCompletePage finishOrder() {
        click(finishButton);
        return new CheckoutCompletePage(driver);
    }
}
