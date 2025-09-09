package com.globant.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(id = "user-name")
    private WebElement usernameInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorBox;

    public LoginPage(WebDriver driver){
        super(driver);
    }

    public LoginPage typeUsername(String username){
        type(usernameInput, username);
        return this;
    }

    public LoginPage typePassword(String password) {
        type(passwordInput, password);
        return this;
    }

    public InventoryPage submitLogin(){
        click(loginButton);
        return  new InventoryPage(driver);
    }

    public InventoryPage loginAs(String username, String password) {
        typeUsername(username);
        typePassword(password);
        return submitLogin();
    }

    public boolean isAt() {
        waitVisible(loginButton);
        return loginButton.isDisplayed();
    }
}