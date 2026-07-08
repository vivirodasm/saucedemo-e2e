Feature: Login de usuarios en Saucedemo

  Scenario: Login con usuario bloqueado
    Given el usuario abre la pagina de Saucedemo en Playwright
    When intenta iniciar sesion con usuario "locked_out_user" y clave "secret_sauce"
    Then deberia ver el mensaje de error "Epic sadface: Sorry, this user has been locked out."
