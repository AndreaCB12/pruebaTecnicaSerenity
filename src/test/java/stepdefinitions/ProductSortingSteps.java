package stepdefinitions;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import java.math.BigDecimal;
import java.util.List;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

import serenity.saucedemo.tasks.ProductSortingTasks;
import serenity.saucedemo.questions.ProductPrices;
import serenity.saucedemo.questions.AscendingPriceOrder;

public class ProductSortingSteps {

    @When("sorts products by price from low to high")
    public void selectProductSorting() {

        theActorInTheSpotlight().attemptsTo(
                ProductSortingTasks.sortByPriceLowToHigh()
        );
    }

    @Then("products should be displayed in ascending price order")
    public void shouldValidateProductSorting() {

        List<BigDecimal> prices =
                theActorInTheSpotlight().asksFor(
                        ProductPrices.forProducts()
                );

        System.out.println("Retrieved prices: " + prices);

        boolean result =
                theActorInTheSpotlight().asksFor(
                        AscendingPriceOrder.isValid()
                );

        if (prices.isEmpty()) {
            throw new AssertionError(
                    "No prices were found on the page"
            );
        }

        if (!result) {
            throw new AssertionError(
                    "Products are not sorted from low to high. Prices: " + prices
            );
        }

        System.out.println("Products are sorted correctly.");
    }
}