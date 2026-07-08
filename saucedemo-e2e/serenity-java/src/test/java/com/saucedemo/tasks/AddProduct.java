package com.saucedemo.tasks;

import com.saucedemo.ui.ProductsPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actions.Click.on;

public class AddProduct implements Task {
    private final String productName;

    public AddProduct(String productName) {
        this.productName = productName;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                on(ProductsPage.addToCartButtonFor(productName)),
                on(ProductsPage.SHOPPING_CART)
        );
    }

    public static AddProduct named(String productName) {
        return instrumented(AddProduct.class, productName);
    }
}
