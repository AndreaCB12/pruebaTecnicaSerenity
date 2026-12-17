package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import serenity.global.data.ExternalTestData;
import serenity.global.data.TestUserData;
import serenity.saucedemo.tasks.CheckoutTasks;
import serenity.saucedemo.questions.CheckoutErrorMessage;
import static org.junit.Assert.assertEquals;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;



public class CheckoutNegativeSteps {

    // negative checkout
    // Negative checkout

    @When("fills out the checkout form using external test data {string}")
    public void fillCheckoutFormWithExternalTestData(String id) {

        // Get information from the CSV
        TestUserData userData = ExternalTestData.findUserData(id);

        // Fill out the form with external data
        theActorInTheSpotlight().attemptsTo(
                CheckoutTasks.fillCheckoutForm(
                        userData.getFirstName(),
                        userData.getLastName(),
                        userData.getPostalCode()));
    }

    @Then("the checkout error message should be {string}")
    public void shouldDisplayCheckoutErrorMessage(String expectedMessage) {

        // Get the message displayed on screen
        String actualMessage = theActorInTheSpotlight().asksFor(
                CheckoutErrorMessage.value()
        );

        // Compare the expected and actual messages
        assertEquals(
                "The checkout error message does not match",
                expectedMessage,
                actualMessage.trim()
        );

        System.out.println("Validated message: " + actualMessage);
    }


}
