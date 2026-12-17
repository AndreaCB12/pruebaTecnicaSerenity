package serenity.saucedemo.tasks;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static serenity.saucedemo.pageobjects.ProductSortingPage.productSortDropdown;
import static serenity.global.web.WebUtils.selectOption;

public class ProductSortingTasks implements Task {

    public static ProductSortingTasks sortByPriceLowToHigh() {
        return instrumented(ProductSortingTasks.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                selectOption(productSortDropdown, "lohi")
        );
    }
}


