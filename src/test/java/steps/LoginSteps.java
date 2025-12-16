package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import pages.LoginPage;


public class LoginSteps {
    private final LoginPage loginPage;

    public LoginSteps(World world) {
        this.loginPage = new LoginPage(world.getDriver());
    }

    @When("completo el formulario de login con el username {string} y el password {string}")
    public void completoElFormulario(String username, String password) {
        loginPage.completeForm(username, password);
    }

    @Then("verifico el mensaje {string}")
    public void verificoElMensaje(String mensajeEsperado) {
        loginPage.verifyMessage(mensajeEsperado);
    }
}

