package com.saucedemo.tasks;

import com.saucedemo.ui.ProductsPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actions.Click.on;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static net.serenitybdd.screenplay.waits.WaitUntil.the;

public class AddProduct implements Task {

    private final String productName;

    public AddProduct(String productName) {
        this.productName = productName;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                the(
                        ProductsPage.addToCartButtonFor(productName),
                        isClickable()
                ).forNoMoreThan(15).seconds(),

                on(ProductsPage.addToCartButtonFor(productName)),

                the(
                        ProductsPage.SHOPPING_CART_BADGE,
                        isVisible()
                ).forNoMoreThan(15).seconds()
        );
    }

    public static AddProduct named(String productName) {
        return instrumented(AddProduct.class, productName);
    }
}