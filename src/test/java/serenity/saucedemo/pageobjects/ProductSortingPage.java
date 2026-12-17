package serenity.saucedemo.pageobjects;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class ProductSortingPage {


    public  static final Target productSortDropdown = Target.the("sort from low to high").located(By.xpath("//select[@data-test='product-sort-container']"));


}
