package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import utilities.Logs;

import java.time.Duration;

public class World {
    private final String mainUrl="https://bonigarcia.dev/selenium-webdriver-java/";

    WebDriver driver;
    public WebDriver getDriver() {
        return driver;
    }

    @Before
    public void setUp() {
        Logs.debug("Inicializando el driver en modo incógnito");

        // Crear opciones de Chrome
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        options.addArguments("--start-maximized");
        options.addArguments("--remote-allow-origins=*");

        // Inicializar el driver con las opciones
        driver= new ChromeDriver(options);

        Logs.debug("Eliminando las cookies");
        driver.manage().deleteAllCookies();

        Logs.debug("Agregando implicit wait");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @After
    public void tearDown() {
        Logs.debug("Cerrando el driver");
        if (driver != null) {
            driver.quit();
        }
    }


    @Given("navego a la pagina de {string}")
    public void navegoALaPaginaDe(String path) {
       final var url= String.format("%s%s",mainUrl,path);
        driver.get(url);

    }
}
