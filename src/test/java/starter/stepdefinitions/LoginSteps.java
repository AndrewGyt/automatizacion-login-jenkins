package starter.stepdefinitions;

import io.cucumber.java.en.*;
import net.serenitybdd.annotations.Steps;
import starter.login.PaginaLogin;
import static org.assertj.core.api.Assertions.assertThat;

public class LoginSteps {

    @Steps
    PaginaLogin pagina;

    @Given("que estoy en la pagina de login local")
    public void abrirPagina() {
        pagina.open();
    }

    @When("ingreso el usuario {string} y la clave {string}")
    public void ingresarCredenciales(String usuario, String clave) {
        pagina.ingresarDatos(usuario, clave);
    }

    @When("hago clic en el boton ingresar")
    public void presionarBoton() {
        pagina.clickIngresar();
    }

    @When("hago clic en cerrar sesion")
    public void presionarLogout() {
        pagina.clickLogout();
    }

    @Then("deberia ver el mensaje de error {string}")
    public void verificarMensaje(String mensajeEsperado) {
        String mensajeReal = pagina.obtenerTextoMensaje();
        assertThat(mensajeReal).isEqualTo(mensajeEsperado);
    }

    @Then("deberia ver el area de bienvenida")
    public void verificarIngresoExitoso() {
        assertThat(pagina.esVisibleBienvenida()).isTrue();
    }

    @Then("deberia ver de nuevo el formulario de login")
    public void verificarSalida() {
        assertThat(pagina.esVisibleFormularioLogin()).isTrue();
    }
}