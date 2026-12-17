
package serenity.saucedemo.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.core.pages.WebElementFacade;

import java.math.BigDecimal;
import java.util.List;

public class CheckoutSubtotal
        implements Question<BigDecimal> {

    public static CheckoutSubtotal value() {
        return new CheckoutSubtotal();
    }

    @Override
    public BigDecimal answeredBy(Actor actor) {

        List<WebElementFacade> elements =
                BrowseTheWeb.as(actor)
                        .findAll("[data-test='subtotal-label']");

        if (elements.isEmpty()) {
            throw new AssertionError(
                    "Checkout subtotal was not found"
            );
        }

        String subtotal = elements.get(0).getText();

        return new BigDecimal(
                subtotal.replace("Item total:", "")
                        .replace("$", "")
                        .trim()
        );
    }
}
