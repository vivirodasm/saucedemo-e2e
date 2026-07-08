package com.saucedemo.questions;

import com.saucedemo.ui.CartPage;
import net.serenitybdd.screenplay.Question;

public class ProductPrice {
    public static Question<String> value() {
        return actor -> CartPage.PRODUCT_PRICE.resolveFor(actor).getText();
    }
}
