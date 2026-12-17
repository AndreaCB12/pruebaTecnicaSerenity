package serenity.saucedemo.pageobjects;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class LogoutPage {

    public  static final Target menuButton = Target.the("Menu button").located(By.xpath("//button[@id='react-burger-menu-btn']"));
    public  static final Target logoutButton = Target.the("Logout button").located(By.xpath("//a[@id='logout_sidebar_link']"));
}
