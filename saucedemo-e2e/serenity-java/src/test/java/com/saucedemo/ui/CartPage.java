package com.saucedemo.ui;

import net.serenitybdd.screenplay.targets.Target;

public class CartPage {
    public static final Target CHECKOUT_BUTTON = Target.the("boton checkout").locatedBy("[data-test='checkout']");
    public static final Target PRODUCT_PRICE = Target.the("precio del producto").locatedBy("[data-test='inventory-item-price']");
}
