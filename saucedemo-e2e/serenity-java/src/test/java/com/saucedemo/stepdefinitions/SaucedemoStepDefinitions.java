package com.saucedemo.stepdefinitions;

import com.saucedemo.questions.ProductPrice;
import com.saucedemo.questions.SuccessfulPurchaseMessage;
import com.saucedemo.tasks.AddProduct;
import com.saucedemo.tasks.CompleteCheckout;
import com.saucedemo.tasks.Login;
import com.saucedemo.tasks.OpenCart;
import com.saucedemo.tasks.OpenSaucedemo;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.ensure.Ensure;
import org.openqa.selenium.WebDriver;

public class SaucedemoStepDefinitions {

    @Managed(uniqueSession = false)
    WebDriver driver;

    Actor usuario;

    @Before
    public void setUp() {
        usuario = Actor.named("Usuario");
        usuario.can(BrowseTheWeb.with(driver));
        driver.manage().deleteAllCookies();
    }

    @Given("el usuario abre la pagina de Saucedemo")
    public void elUsuarioAbreLaPaginaDeSaucedemo() {
        usuario.attemptsTo(OpenSaucedemo.page());
    }

    @When("el usuario inicia sesion con usuario {string} y clave {string}")
    public void iniciaSesionConUsuarioYClave(String username, String password) {
        usuario.attemptsTo(Login.withCredentials(username, password));
    }

    @When("el usuario agrega el producto {string} al carrito")
    public void agregaElProductoAlCarrito(String productName) {
    usuario.attemptsTo(
            AddProduct.named(productName),
            OpenCart.page());
    }

    @When("completa el checkout con nombre {string}, apellido {string} y codigo postal {string}")
    public void completaElCheckout(String firstName, String lastName, String postalCode) {
        usuario.attemptsTo(CompleteCheckout.withData(firstName, lastName, postalCode));
    }

    @Then("deberia ver el mensaje de compra exitosa {string}")
    public void deberiaVerElMensajeDeCompraExitosa(String expectedMessage) {
        usuario.attemptsTo(
                Ensure.that(SuccessfulPurchaseMessage.text()).isEqualTo(expectedMessage)
        );
    }

    @Then("el precio del producto en el carrito deberia ser {string}")
    public void elPrecioDelProductoEnElCarritoDeberiaSer(String expectedPrice) {
        usuario.attemptsTo(
                Ensure.that(ProductPrice.value()).isEqualTo(expectedPrice)
        );
    }
}