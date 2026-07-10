package com.saucedemo.tasks;

import com.saucedemo.ui.LoginPage;
import com.saucedemo.ui.ProductsPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actions.Click.on;
import static net.serenitybdd.screenplay.actions.Enter.theValue;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.waits.WaitUntil.the;

public class Login implements Task {
    private final String username;
    private final String password;

    public Login(String username, String password) {
        this.username = username;
        this.password = password;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                the(LoginPage.USERNAME, isClickable()).forNoMoreThan(15).seconds(),
                theValue(username).into(LoginPage.USERNAME),

                the(LoginPage.PASSWORD, isClickable()).forNoMoreThan(15).seconds(),
                theValue(password).into(LoginPage.PASSWORD),

                the(LoginPage.LOGIN_BUTTON, isClickable()).forNoMoreThan(15).seconds(),
                on(LoginPage.LOGIN_BUTTON),

                the(ProductsPage.SHOPPING_CART, isClickable()).forNoMoreThan(15).seconds()
        );
    }

    public static Login withCredentials(String username, String password) {
        return instrumented(Login.class, username, password);
    }
}