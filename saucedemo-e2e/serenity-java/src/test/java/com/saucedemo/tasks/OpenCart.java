package com.saucedemo.tasks;

import com.saucedemo.ui.ProductsPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actions.Click.on;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.waits.WaitUntil.the;

public class OpenCart implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                the(ProductsPage.SHOPPING_CART, isClickable()).forNoMoreThan(15).seconds(),
                on(ProductsPage.SHOPPING_CART)
        );

        String currentUrl = BrowseTheWeb.as(actor).getDriver().getCurrentUrl();

        if (!currentUrl.contains("cart.html")) {
            BrowseTheWeb.as(actor).getDriver().get("https://www.saucedemo.com/cart.html");
        }
    }

    public static OpenCart page() {
        return instrumented(OpenCart.class);
    }
}