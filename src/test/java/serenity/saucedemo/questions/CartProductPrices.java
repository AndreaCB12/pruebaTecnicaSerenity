
package serenity.saucedemo.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.core.pages.WebElementFacade;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

public class CartProductPrices
        implements Question<List<BigDecimal>> {

    public static CartProductPrices value() {
        return new CartProductPrices();
    }

    @Override
    public List<BigDecimal> answeredBy(Actor actor) {

        List<WebElementFacade> elements =
                BrowseTheWeb.as(actor)
                        .findAll("[data-test='inventory-item-price']");

        return elements.stream()
                .map(WebElementFacade::getText)
                .map(price -> new BigDecimal(
                        price.replace("$", "").trim()
                ))
                .collect(Collectors.toList());
    }
}
