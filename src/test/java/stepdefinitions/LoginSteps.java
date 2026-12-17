package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.thucydides.model.environment.SystemEnvironmentVariables;
import net.thucydides.model.util.EnvironmentVariables;
import org.openqa.selenium.WebDriver;
import serenity.global.data.ExternalTestData;
import serenity.global.data.TestUserData;
import serenity.global.web.WebUtils;
import serenity.saucedemo.tasks.LoginTasks;
import serenity.saucedemo.pageobjects.LoginPage;

import static net.serenitybdd.screenplay.questions.WebElementQuestion.the;

//import net.serenitybdd.screenplay.ensure.Ensure;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsOnlyText;

public class LoginSteps extends WebUtils {

    @Managed(driver = "chrome")
    WebDriver driver;

    @Given("the user is on the SauceDemo login page")
    public void theUserIsOnTheSauceDemoLoginPage() {
        OnStage.setTheStage(new OnlineCast());

        EnvironmentVariables env = SystemEnvironmentVariables.currentEnvironmentVariables();
        String url = EnvironmentSpecificConfiguration.from(env).getOptionalProperty("webdriver.base.url").orElseThrow(() -> new IllegalStateException("webdriver.base.url is not defined in serenity.properties"));

        theActorCalled("Test User");
        theActorInTheSpotlight().attemptsTo(Open.url(url));
    }

    @When("the user logs in with username {string} and password {string}")
    public void theUserLogsIn(String username, String password) {
        theActorInTheSpotlight().attemptsTo(LoginTasks.login(username, password));
    }

    @Then("the products page should display the title {string}")
    public void shouldDisplayProductsPageTitle(String title) {
        theActorInTheSpotlight().should(
                seeThat(the(LoginPage.productsTitle), containsOnlyText(title))

        );


    }

    @Then("the login error message should be {string}")
    public void shouldDisplayLoginErrorMessage(String message) {
        theActorInTheSpotlight().should(
                seeThat(the(LoginPage.loginErrorMessage), containsOnlyText(message))
        );
    }


    @When("logs in using external test data {string}")
    public void loginWithExternalTestData(String id) {

        // Get data from the CSV
        TestUserData userData = ExternalTestData.findUserData(id);

        // Store data in the Actor memory
        theActorInTheSpotlight().remember("userData", userData);

        System.out.println("Retrieved username: " + userData.getUsername());

        // Perform login
        theActorInTheSpotlight().attemptsTo(
                LoginTasks.login(
                        userData.getUsername(),
                        userData.getPassword()
                )
        );
    }


}
