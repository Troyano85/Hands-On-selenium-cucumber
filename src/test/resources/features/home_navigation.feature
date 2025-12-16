Feature: Navegación principal del sitio
  Como usuario
  Quiero verificar titulo y logo

  Scenario: Abrir la página principal
    Given navego a la pagina de ""
    Then verifico que tenga titulo y logo
    And verifico que el titulo de la pagina sea "Hands-On Selenium WebDriver with Java"
