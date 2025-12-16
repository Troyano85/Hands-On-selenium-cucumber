Feature: Login

  Background: precondicion
    Given navego a la pagina de "login-slow.html"

  Scenario Outline: Validar login
    When completo el formulario de login con el username "<username>" y el password "<password>"
    Then verifico el mensaje "<message>"

    Examples:
      | username | password | message             |
      | ferch    | 123      | Invalid credentials |
      | user     | user     | Login successful    |
