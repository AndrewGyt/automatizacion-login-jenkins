Feature: Autenticacion del Sistema Modasoft

  Scenario: 1. Login exitoso y Logout
    Given que estoy en la pagina de login local
    When ingreso el usuario "admin" y la clave "serenity123"
    And hago clic en el boton ingresar
    Then deberia ver el area de bienvenida
    When hago clic en cerrar sesion
    Then deberia ver de nuevo el formulario de login

  Scenario: 2. Validacion de campos vacios
    Given que estoy en la pagina de login local
    When hago clic en el boton ingresar
    Then deberia ver el mensaje de error "Por favor complete los campos"

  # Esto ejecutará la prueba 3 veces con datos distintos
  Scenario Outline: 3. Credenciales incorrectas
    Given que estoy en la pagina de login local
    When ingreso el usuario "<usuario>" y la clave "<clave>"
    And hago clic en el boton ingresar
    Then deberia ver el mensaje de error "Credenciales inválidas"

    Examples:
      | usuario | clave       |
      | admin   | claveMala   |
      | pepe    | serenity123 |
      | hacker  | 123456      |