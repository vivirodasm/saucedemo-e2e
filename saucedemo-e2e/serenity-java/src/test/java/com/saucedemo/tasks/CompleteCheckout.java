package com.saucedemo.tasks;

import com.saucedemo.ui.CartPage;
import com.saucedemo.ui.CheckoutPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actions.Click.on;
import static net.serenitybdd.screenplay.actions.Enter.theValue;

public class CompleteCheckout implements Task {
    private final String firstName;
    private final String lastName;
    private final String postalCode;

    public CompleteCheckout(String firstName, String lastName, String postalCode) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.postalCode = postalCode;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                on(CartPage.CHECKOUT_BUTTON),
                theValue(firstName).into(CheckoutPage.FIRST_NAME),
                theValue(lastName).into(CheckoutPage.LAST_NAME),
                theValue(postalCode).into(CheckoutPage.POSTAL_CODE),
                on(CheckoutPage.CONTINUE_BUTTON),
                on(CheckoutPage.FINISH_BUTTON)
        );
    }

    public static CompleteCheckout withData(String firstName, String lastName, String postalCode) {
        return instrumented(CompleteCheckout.class, firstName, lastName, postalCode);
    }
}
