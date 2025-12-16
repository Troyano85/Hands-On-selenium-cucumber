package pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.BasePage;
import utilities.Logs;

public class LoginPage extends BasePage {

    private final By inputUsername = By.id("username");
    private final By inputPassword = By.id("password");
    private final By buttonLogin = By.cssSelector("button[type='submit']");
    private final By errorMessage = By.id("invalid");
    private final By successMessage = By.id("success");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void verifyPage() {
        Logs.info("Verificando la página de Login");

        Assertions.assertAll(
                () -> Assertions.assertTrue(isDisplayed(inputUsername),
                        "El campo username no está visible"),
                () -> Assertions.assertTrue(isDisplayed(inputPassword),
                        "El campo password no está visible"),
                () -> Assertions.assertTrue(isDisplayed(buttonLogin),
                        "El botón login no está visible")
        );
    }

    public void completeForm(String username, String password) {
        Logs.info("Completando formulario de login");

        type(inputUsername, username);
        type(inputPassword, password);
        click(buttonLogin);
    }

    public void verifyMessage(String expectedMessage) {
        Logs.info("Verificando mensaje esperado");

        By messageLocator = expectedMessage.equals("Login successful")
                ? successMessage
                : errorMessage;

        Assertions.assertAll(
                () -> Assertions.assertTrue(
                        isDisplayed(messageLocator),
                        "El mensaje no se muestra"),
                () -> Assertions.assertEquals(
                        expectedMessage,
                        find(messageLocator).getText(),
                        "El mensaje no coincide")
        );
    }
}


