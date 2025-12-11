Feature: Login en Pagina Local

  Scenario: Ingreso exitoso
    Given que estoy en la pagina de login local
    When ingreso el usuario "admin" y la clave "serenity123"
    And hago clic en el boton ingresar
    Then deberia ver el mensaje de exito "Bienvenido al Sistema"