package serenity.saucedemo.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import static serenity.saucedemo.pageobjects.CheckoutPage.checkoutErrorMessage;

public class CheckoutErrorMessage implements Question<String> {

    public static CheckoutErrorMessage value() {
        return new CheckoutErrorMessage();
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(checkoutErrorMessage).answeredBy(actor);
    }
}
