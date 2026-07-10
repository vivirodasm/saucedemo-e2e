package com.saucedemo.questions;

import com.saucedemo.ui.CheckoutPage;
import net.serenitybdd.screenplay.Question;

public class SuccessfulPurchaseMessage {

    public static Question<String> text() {
        return actor -> CheckoutPage.COMPLETE_MESSAGE
                .resolveFor(actor)
                .waitUntilVisible()
                .getText();
    }
}