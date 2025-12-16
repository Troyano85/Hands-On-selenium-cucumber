package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.HomePage;

public class HomeSteps {
    private final HomePage homePage;

    public HomeSteps(World world) {
        this.homePage = new HomePage(world.getDriver());
    }

    @Then("verifico que tenga titulo y logo")
    public void verificoTituloYLogo() {
        homePage.verifyPage();
    }

    @And("verifico que el titulo de la pagina sea {string}")
    public void verificoElTituloPaginaSea(String titleExpected) {
        homePage.verifyTitle(titleExpected);
    }
}
