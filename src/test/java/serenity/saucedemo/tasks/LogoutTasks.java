package serenity.saucedemo.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import serenity.global.web.WebUtils;

import static serenity.saucedemo.pageobjects.LoginPage.*;
import static serenity.saucedemo.pageobjects.LogoutPage.menuButton;
import static serenity.saucedemo.pageobjects.LogoutPage.logoutButton;

public class LogoutTasks extends WebUtils{
        public static Performable logout() {
            return Task.where("log out of SauceDemo",
                    WebUtils.clickOn(menuButton),
                    WebUtils.clickOn(logoutButton)

            );
        }
    }
