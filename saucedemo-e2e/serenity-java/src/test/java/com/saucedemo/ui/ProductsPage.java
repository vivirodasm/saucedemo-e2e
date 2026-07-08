package com.saucedemo.ui;

import net.serenitybdd.screenplay.targets.Target;

public class ProductsPage {
    public static Target addToCartButtonFor(String productName) {
        String id = productName.toLowerCase().replace(" ", "-");
        return Target.the("boton agregar producto " + productName)
                .locatedBy("[data-test='add-to-cart-" + id + "']");
    }

    public static final Target SHOPPING_CART = Target.the("carrito de compras")
            .locatedBy("[data-test='shopping-cart-link']");
}
