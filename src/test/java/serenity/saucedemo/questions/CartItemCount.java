
package serenity.saucedemo.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.core.pages.WebElementFacade;

import java.util.List;

public class CartItemCount
        implements Question<Integer> {

    public static CartItemCount value() {
        return new CartItemCount();
    }

    @Override
    public Integer answeredBy(Actor actor) {

        List<WebElementFacade> elements =
                BrowseTheWeb.as(actor)
                        .findAll("[data-test='shopping-cart-badge']");

        if (elements.isEmpty()) {
            return 0;
        }

        return Integer.parseInt(
                elements.get(0).getText().trim()
        );
    }
}

