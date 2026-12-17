package serenity.saucedemo.pageobjects;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class CartPage {

    public  static final Target bikeLightAddButton = Target.the("Bike Light product").located(By.xpath("//button[@id='add-to-cart-sauce-labs-bike-light']"));
    public  static final Target backpackAddButton = Target.the("Backpack product").located(By.xpath("//button[@id='add-to-cart-sauce-labs-backpack']"));
    public  static final Target shoppingCartButton = Target.the("Shopping cart button").located(By.xpath("//div[@id='shopping_cart_container']"));
    public  static final Target checkoutButton = Target.the("checkout button").located(By.xpath("//button[@id='checkout']"));

    //public static final Target checkoutButton = Target.the("Checkout button").located(By.cssSelector("[data-test='checkout']"));

    //Fill out the checkout form

    public  static final Target firstNameInput = Target.the("Enter first name").located(By.xpath("//input[@id='first-name']"));
    public  static final Target lastNameInput = Target.the("Enter last name").located(By.xpath("//input[@id='last-name']"));

    public  static final Target postalCodeInput = Target.the("Postal code input").located(By.xpath("//input[@id='postal-code']"));

    public  static final Target continueCheckoutButton = Target.the("Continue checkout button").located(By.xpath("//input[@id='continue']"));

}
