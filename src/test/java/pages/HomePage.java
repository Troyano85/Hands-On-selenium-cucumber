package pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.BasePage;
import utilities.Logs;

public class HomePage extends BasePage {

    private final By pageTitle = By.className("display-4");
    private final By pageLogo = By.className("img-fluid");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void verifyPage() {
        Logs.info("Verificando la pagina de Home");
        Assertions.assertAll(
                () -> Assertions.assertTrue(isDisplayed(pageTitle), "El título principal no está visible"),
                () -> Assertions.assertTrue(isDisplayed(pageLogo), "El logo  principal no está visible")
        );
    }

    public void verifyTitle(String expectedTitle) {
        Logs.info("Verificando título de la página Home");

        Assertions.assertEquals(
                expectedTitle, find(pageTitle).getText(), "El título mostrado no es el esperado"
        );
    }

}
