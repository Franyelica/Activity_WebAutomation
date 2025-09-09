package com.globant.automation.tests;

import com.globant.automation.pages.InventoryPage;
import com.globant.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest{

    @Test(testName = "Validate login with standard user")
    public void loginShouldSucceedWithStandardUser(){
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isAt(), "Login no cargo correctamente");

        InventoryPage inventoryPage = loginPage.loginAs(STD_USER, PASSWORD);
        Assert.assertTrue(inventoryPage.isAt(), "Login fallo o no se llego a la pagina de productos");
    }
}
