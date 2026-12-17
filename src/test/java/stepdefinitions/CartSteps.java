
package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import io.cucumber.java.en.When;
import serenity.global.web.task.WaitForDownload;
import serenity.global.web.task.ClearDownloads;
import serenity.saucedemo.tasks.CartTasks;
import serenity.saucedemo.questions.CartItemCount;
import serenity.saucedemo.questions.CartProductPrices;
import serenity.saucedemo.questions.CartProducts;
import serenity.saucedemo.questions.CheckoutSubtotal;
import serenity.global.web.task.ReadPdfContent;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class CartSteps {

    // Add both products
    @And("adds Sauce Labs Backpack and Sauce Labs Bike Light to the cart")
    public void addBackpackAndBikeLightToCart() {

        theActorInTheSpotlight().attemptsTo(
                CartTasks.addProducts()
        );
    }

    // Open the cart
    @And("opens the shopping cart")
    public void openShoppingCart() {

        theActorInTheSpotlight().attemptsTo(
                CartTasks.openCart()
        );
    }

    // Validate added products
    @Then("the two added products should be displayed")
    public void shouldDisplayBothAddedProducts() {

        List<String> products =
                theActorInTheSpotlight().asksFor(
                        CartProducts.value()
                );

        System.out.println("Products found: " + products);

        List<String> expectedProducts = Arrays.asList(
                "Sauce Labs Backpack",
                "Sauce Labs Bike Light"
        );

        if (products.size() != 2 ||
                !products.containsAll(expectedProducts)) {

            throw new AssertionError(
                    "Products do not match: " + products
            );
        }

        System.out.println("Both products are in the cart.");
    }

    // Validate cart item count
    @And("the cart counter should show 2 items")
    public void shouldDisplayTwoCartItems() {

        Integer count = theActorInTheSpotlight().asksFor(CartItemCount.value());

        System.out.println("Cart item count: " + count);

        if (count != 2) {
            throw new AssertionError(
                    "Expected 2 items, but found: " + count
            );
        }
        theActorInTheSpotlight().attemptsTo(CartTasks.clickCheckout());

    }

    // Validate subtotal
    @And("the subtotal should equal the sum of the product prices")
    public void shouldValidateSubtotal() {

        // Continue to the order overview
        theActorInTheSpotlight().attemptsTo(CartTasks.completePurchase());


        List<BigDecimal> prices =
                theActorInTheSpotlight().asksFor(
                        CartProductPrices.value()
                );

        BigDecimal priceSum = prices.stream()
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal subtotal =
                theActorInTheSpotlight().asksFor(
                        CheckoutSubtotal.value()
                );

        System.out.println("Retrieved prices: " + prices);
        System.out.println("Calculated sum: " + priceSum);
        System.out.println("SauceDemo subtotal: " + subtotal);

        if (prices.size() != 2) {
            throw new AssertionError(
                    "Expected two prices, but found: " + prices
            );
        }

        if (priceSum.compareTo(subtotal) != 0) {
            throw new AssertionError(
                    "Subtotal mismatch. Calculated: "
                            + priceSum + " / Page: " + subtotal
            );
        }

        theActorInTheSpotlight().attemptsTo(CartTasks.finishPurchase());

        System.out.println("Subtotal validated successfully.");

        theActorInTheSpotlight().attemptsTo(ClearDownloads.downloadsFolder());
        theActorInTheSpotlight().attemptsTo(CartTasks.generatePdf());
        theActorInTheSpotlight().attemptsTo(WaitForDownload.downloadedFile());
        String content = theActorInTheSpotlight().asksFor(ReadPdfContent.value());

        String normalizedText = content.replaceAll("\\s+", " ");

        String[] tokens = content.toString().split("\\s");

        System.out.println("========== PDF CONTENT ==========");
        System.out.println(content);

    }
}












