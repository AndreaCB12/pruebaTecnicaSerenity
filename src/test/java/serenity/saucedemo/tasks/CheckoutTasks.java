package serenity.saucedemo.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import serenity.global.web.WebUtils;


import static serenity.saucedemo.pageobjects.CartPage.*;

public class CheckoutTasks
{

    public static Performable fillCheckoutForm(
            String firstName,
            String lastName,
            String postalCode) {

        return Task.where("complete the negative checkout form",

                WebUtils.enterText(firstName, firstNameInput),
                WebUtils.enterText(lastName, lastNameInput),
                WebUtils.enterText(postalCode, postalCodeInput),
                WebUtils.clickOn(continueCheckoutButton)
        );
    }
}
