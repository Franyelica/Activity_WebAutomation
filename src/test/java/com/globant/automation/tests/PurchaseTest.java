package com.globant.automation.tests;

import com.globant.automation.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PurchaseTest extends BaseTest{

    @Test
    public void userCanPurchaseAProduct() {
// Login
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventory = loginPage.loginAs(STD_USER, PASSWORD);
        Assert.assertTrue(inventory.isAt(), "No se llegó a la página de Products");

//validar antes de ir al carrito
        inventory.addFirstProductToCart();
        Assert.assertTrue(inventory.hasProductInCart(), "El producto no se agregó al carrito");
        //ir al carrito
        CartPage cart = inventory.goToCart();
        Assert.assertTrue(cart.isAt(), "No se cargó la página del carrito");

        //ir al checkout
        CheckoutPage checkout = cart.clickCheckout();
        checkout.fillInformation("Franyelica", "Tester", "05001");

// Finalizar la orden
        CheckoutCompletePage complete = checkout.finishOrder();
        Assert.assertTrue(complete.isOrderComplete(), "El mensaje de confirmación no apareció");
    }
}
