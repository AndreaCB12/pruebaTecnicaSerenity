package serenity.global.web;

import net.serenitybdd.core.Serenity;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.DriverTask;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.questions.WebElementQuestion;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.Wait;
import net.serenitybdd.core.annotations.findby.By;

import org.openqa.selenium.JavascriptExecutor;
import net.serenitybdd.screenplay.targets.ByTarget;

import java.util.Set;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class WebUtils {
    public static Performable enterText(String normalizedText, Target element) {
        waitFor(element);

        return Enter.theValue(normalizedText).into(element);
    }

    public static Performable clickOn(Target element) {
        waitFor(element);
        waitUntilEnabled(element);

        return Click.on(element);
    }

    public static Performable clickOnJs(Target element){
        waitFor(element);
        waitUntilEnabled(element);
        JavascriptExecutor js = (JavascriptExecutor) Serenity.getDriver();
        String xpath =((By.ByXPath) ((ByTarget) element).getLocator()).getRemoteParameters().value().toString();
        js.executeScript("arguments[0].click();", Serenity.getDriver().findElement(By.xpath(xpath)));
        Actor actor = theActorInTheSpotlight();
        actor.should("Click on element "+element);
        return null;
    }
    public static Performable waitFor(Target elements) {
        return Wait.until(
                WebElementQuestion.the(elements), WebElementStateMatchers.isPresent()
        ).forNoMoreThan(30).seconds();
    }

    public static Performable waitUntilEnabled(Target elements) {
        return Wait.until(
                WebElementQuestion.the(elements), WebElementStateMatchers.isEnabled()
        ).forNoMoreThan(30).seconds();
    }
    public static Performable verifyElementExists(Target elements) {
        return Wait.until(
                WebElementQuestion.the(elements), WebElementStateMatchers.isPresent()
        ).forNoMoreThan(5).seconds();
    }
    public static Performable selectOption(Target element, String value) {
        return SelectFromOptions.byValue(value).from(element);
    }



    public static Performable waitUntilGone(Target elements) {
        return Wait.until(
                //  WebElementQuestion.the(elements), WebElementStateMatchers.isNotPresent()
                WebElementQuestion.the(elements), WebElementStateMatchers.isNotPresent()
        ).forNoMoreThan(160).minutes();
    }



    public static  String getText(Target element) {
        Actor actor = theActorInTheSpotlight();
        return Text.of(element).answeredBy(actor).toString();
    }

    public static String getCurrentWindowTitle() {
        Actor actor = theActorInTheSpotlight();
        return BrowseTheWeb.as(actor).getTitle();
    }

    public static String getUrl() {
        return Serenity.getDriver().getCurrentUrl();
    }


    public static Performable switchToNewWindow() {

        String currentWindow = Serenity.getDriver().getWindowHandle();
        Set<String> allWindows = Serenity.getDriver().getWindowHandles();

        for (String window : allWindows) {
            if (!window.contentEquals(currentWindow)) {
                Serenity.getDriver().switchTo().window(window);
                break;
            }
        }

        return new DriverTask(driver -> driver.switchTo().window(getCurrentWindowTitle()));
    }



    public static String getColor(Target element) {
        String xpath = ((By.ByXPath) ((ByTarget) element).getLocator()).getRemoteParameters().value().toString();
        String rgbColor = Serenity.getDriver().findElement(By.xpath(xpath)).getCssValue("background-color").toString();
        String hexColor = convertRgbToHex(rgbColor);
        return hexColor;

    }


    public static String convertRgbToHex(String colorRgb) {
        String hexColor = null;
        switch (colorRgb) {
            case "rgba(0, 122, 188, 1)":
                hexColor = "blue";
                break;
            case "color rgba(0, 122, 188, 2)":
                hexColor = "blue";
                break;

        }
        return hexColor;
    }


    public static Performable switchToFrame(String frameName) {
        return new DriverTask(driver -> Serenity.getDriver().switchTo().frame(frameName));
    }






}
