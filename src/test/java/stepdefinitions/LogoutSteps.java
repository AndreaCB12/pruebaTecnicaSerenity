package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.questions.WebElementQuestion;
import serenity.saucedemo.tasks.LogoutTasks;
import serenity.saucedemo.pageobjects.LoginPage;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class LogoutSteps {
    @When("selects the logout option")
    public void selectLogoutOption() {

        theActorInTheSpotlight().attemptsTo(LogoutTasks.logout());
    }
    @Then("the login page should be displayed again")
    public void shouldReturnToLoginPage() {

        boolean result = theActorInTheSpotlight().asksFor(WebElementQuestion.the(LoginPage.usernameInput)).isVisible();

        if (!result) {
            throw new AssertionError(
                    "The login page was not displayed again"
            );
        }

        System.out.println("Logout successful");

        System.out.println("Logout successful");
    }
}
