package serenity.saucedemo.pageobjects;

import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.core.annotations.findby.By;

public class LoginPage {
    public  static final Target usernameInput = Target.the("username").located(By.xpath("//*[@id='user-name']"));
    public  static final Target passwordInput = Target.the("password").located(By.xpath("//*[@id='password']"));
    public  static final Target loginButton = Target.the("log in").located(By.xpath("//*[@id='login-button']"));

    //products home page title
    public  static final Target productsTitle = Target.the("Products page title").located(By.xpath("//*[@class='title']"));

    // Rejected login message

    public  static final Target loginErrorMessage = Target.the("Rejected login").located(By.xpath("//*[@role='alert']"));


}
