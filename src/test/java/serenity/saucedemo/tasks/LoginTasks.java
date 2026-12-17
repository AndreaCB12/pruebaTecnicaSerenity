package serenity.saucedemo.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import serenity.global.web.WebUtils;

import static serenity.saucedemo.pageobjects.LoginPage.*;

public class LoginTasks extends WebUtils {
    public static Performable login(String username, String password){
        return Task.where("Log in to SauceDemo",
                WebUtils.enterText(username, usernameInput),
                WebUtils.enterText(password, passwordInput),
                WebUtils.clickOn(loginButton)
        );
    }
}
