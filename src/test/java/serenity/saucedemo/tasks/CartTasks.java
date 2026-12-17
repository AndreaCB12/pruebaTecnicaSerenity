
package serenity.saucedemo.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import serenity.global.web.WebUtils;

import static serenity.saucedemo.pageobjects.CartPage.*;
import static serenity.saucedemo.pageobjects.CheckoutPage.*;

public class CartTasks extends WebUtils {

    // Add products to the cart
    public static Performable addProducts() {

        return Task.where("add products to the cart",

                WebUtils.clickOn(bikeLightAddButton),
                WebUtils.clickOn(backpackAddButton)

        );
    }

    // Open the cart
    public static Performable openCart() {

        return Task.where("open the shopping cart",

                WebUtils.clickOn(shoppingCartButton)

        );
    }

    public static Performable clickCheckout() {
        return Task.where("click the checkout button",
                WebUtils.clickOn(checkoutButton)
        );
    }

    // Continue to checkout
    public static Performable completePurchase() {

        return Task.where("continue checkout",

                WebUtils.enterText("Test", firstNameInput),
                WebUtils.enterText("User", lastNameInput),
                WebUtils.enterText("111001", postalCodeInput),

                WebUtils.clickOn(continueCheckoutButton)

        );
    }

    public static Performable finishPurchase() {

        return Task.where("continue checkout",

                WebUtils.clickOn(finishCheckoutButton),
                WebUtils.clickOn(orderConfirmationMessage)
        );
    }

    public static Performable generatePdf() {
        return Task.where("Click the generate PDF button",
                WebUtils.clickOn(generatePdfButton)
        );
    }
}


