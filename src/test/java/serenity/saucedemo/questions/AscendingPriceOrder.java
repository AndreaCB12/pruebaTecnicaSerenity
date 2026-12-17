package serenity.saucedemo.questions;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AscendingPriceOrder

     implements Question<Boolean> {

        public static AscendingPriceOrder isValid() {
            return new AscendingPriceOrder();
        }

        @Override
        public Boolean answeredBy(Actor actor) {

            List<BigDecimal> prices =
                    actor.asksFor(ProductPrices.forProducts());

            List<BigDecimal> sortedPrices =
                    new ArrayList<>(prices);

            Collections.sort(sortedPrices);

            return prices.equals(sortedPrices);
        }
}
