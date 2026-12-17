package serenity.saucedemo.pageobjects;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class CheckoutPage {

    public  static final Target finishCheckoutButton = Target.the("Finish checkout button").located(By.xpath("//button[@id='finish']"));


    //display message "Thank you for your order!"

    public  static final Target orderConfirmationMessage = Target.the("Order confirmation message").located(By.xpath("//h2[@data-test='complete-header']"));

    //Generate PDF

    public  static final Target generatePdfButton = Target.the("Generate PDF button").located(By.xpath("//button[@id='generate-pdf-order']"));

    public static final Target checkoutErrorMessage = Target.the("Checkout error message").located(By.cssSelector("[data-test='error']"));
}
