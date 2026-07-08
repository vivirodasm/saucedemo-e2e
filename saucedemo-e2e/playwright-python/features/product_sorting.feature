Feature: Ordenamiento de productos en Saucedemo

  Scenario: Ordenar productos por precio de menor a mayor
    Given el usuario abre la pagina de Saucedemo en Playwright
    When inicia sesion en Playwright con usuario "standard_user" y clave "secret_sauce"
    And ordena los productos por precio de menor a mayor
    Then los productos deberian mostrarse ordenados ascendentemente por precio
