package serenity.saucedemo.questions;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

import java.util.List;
import java.util.stream.Collectors;

public class CartProducts
        implements Question<List<String>> {

    public static CartProducts value() {
        return new CartProducts();
    }

    @Override
    public List<String> answeredBy(Actor actor) {

        List<WebElementFacade> elements =
                BrowseTheWeb.as(actor)
                        .findAll("[data-test='inventory-item-name']");

        return elements.stream()
                .map(WebElementFacade::getText)
                .collect(Collectors.toList());
    }
}


