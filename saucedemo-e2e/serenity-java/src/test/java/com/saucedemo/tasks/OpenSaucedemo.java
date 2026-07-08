package com.saucedemo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actions.Open.url;

public class OpenSaucedemo implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(url("https://www.saucedemo.com/"));
    }

    public static OpenSaucedemo page() {
        return instrumented(OpenSaucedemo.class);
    }
}
