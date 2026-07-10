package com.saucedemo.tasks;

import com.saucedemo.ui.CartPage;
import com.saucedemo.ui.CheckoutPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actions.Click.on;
import static net.serenitybdd.screenplay.actions.Enter.theValue;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static net.serenitybdd.screenplay.waits.WaitUntil.the;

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
        var driver = BrowseTheWeb.as(actor).getDriver();

        actor.attemptsTo(
                the(CartPage.CHECKOUT_BUTTON, isClickable()).forNoMoreThan(15).seconds(),
                on(CartPage.CHECKOUT_BUTTON)
        );

        driver.get("https://www.saucedemo.com/checkout-step-one.html");

        actor.attemptsTo(
                the(CheckoutPage.FIRST_NAME, isVisible()).forNoMoreThan(15).seconds(),
                theValue(firstName).into(CheckoutPage.FIRST_NAME),
                theValue(lastName).into(CheckoutPage.LAST_NAME),
                theValue(postalCode).into(CheckoutPage.POSTAL_CODE),

                the(CheckoutPage.CONTINUE_BUTTON, isClickable()).forNoMoreThan(15).seconds(),
                on(CheckoutPage.CONTINUE_BUTTON)
        );

        driver.get("https://www.saucedemo.com/checkout-step-two.html");

        actor.attemptsTo(
                the(CheckoutPage.FINISH_BUTTON, isClickable()).forNoMoreThan(15).seconds(),
                on(CheckoutPage.FINISH_BUTTON)
        );

        driver.get("https://www.saucedemo.com/checkout-complete.html");

        actor.attemptsTo(
                the(CheckoutPage.COMPLETE_MESSAGE, isVisible()).forNoMoreThan(15).seconds()
        );
    }

    public static CompleteCheckout withData(
            String firstName,
            String lastName,
            String postalCode
    ) {
        return instrumented(
                CompleteCheckout.class,
                firstName,
                lastName,
                postalCode
        );
    }
}