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

    @And("hago clic en el boton ingresar")
    public void presionarBoton() {
        pagina.clickIngresar();
    }

    @Then("deberia ver el mensaje de exito {string}")
    public void verificarMensaje(String mensajeEsperado) {
        String mensajeReal = pagina.obtenerTextoMensaje();
        assertThat(mensajeReal).isEqualTo(mensajeEsperado);
    }
}