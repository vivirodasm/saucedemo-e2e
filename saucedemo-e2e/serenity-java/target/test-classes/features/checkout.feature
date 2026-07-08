Feature: Compra de productos en Saucedemo

  Scenario: Comprar un producto exitosamente
    Given el usuario abre la pagina de Saucedemo
    When el usuario inicia sesion con usuario "standard_user" y clave "secret_sauce"
    And el usuario agrega el producto "Sauce Labs Backpack" al carrito
    And completa el checkout con nombre "Juan", apellido "Perez" y codigo postal "110111"
    Then deberia ver el mensaje de compra exitosa "Thank you for your order!"

  Scenario: Validar el precio de un producto en el carrito
    Given el usuario abre la pagina de Saucedemo
    When el usuario inicia sesion con usuario "standard_user" y clave "secret_sauce"
    And el usuario agrega el producto "Sauce Labs Bike Light" al carrito
    Then el precio del producto en el carrito deberia ser "$9.99"