from behave import given, when, then
from playwright.sync_api import expect


@given('el usuario abre la pagina de Saucedemo en Playwright')
def step_open_saucedemo(context):
    context.page.goto("https://www.saucedemo.com/")


@when('intenta iniciar sesion con usuario "{username}" y clave "{password}"')
def step_login_attempt(context, username, password):
    context.page.locator("[data-test='username']").fill(username)
    context.page.locator("[data-test='password']").fill(password)
    context.page.locator("[data-test='login-button']").click()


@when('inicia sesion en Playwright con usuario "{username}" y clave "{password}"')
def step_login_success(context, username, password):
    context.page.locator("[data-test='username']").fill(username)
    context.page.locator("[data-test='password']").fill(password)
    context.page.locator("[data-test='login-button']").click()
    expect(context.page.locator("[data-test='title']")).to_have_text("Products")


@then('deberia ver el mensaje de error "{expected_message}"')
def step_validate_error_message(context, expected_message):
    error = context.page.locator("[data-test='error']")
    expect(error).to_have_text(expected_message)


@when('ordena los productos por precio de menor a mayor')
def step_sort_products_low_to_high(context):
    context.page.locator("[data-test='product-sort-container']").select_option("lohi")


@then('los productos deberian mostrarse ordenados ascendentemente por precio')
def step_validate_price_order(context):
    price_elements = context.page.locator("[data-test='inventory-item-price']").all_text_contents()
    prices = []
    for price in price_elements:
        prices.append(float(price.replace("$", "")))

    assert prices == sorted(prices), f"Los precios no estan ordenados: {prices}"
