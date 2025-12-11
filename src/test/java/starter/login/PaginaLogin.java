package starter.login;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class PaginaLogin extends PageObject {

    // Estos IDs deben coincidir con tu index.html
    private final By CAMPO_USUARIO = By.id("usuario");
    private final By CAMPO_CLAVE = By.id("password");
    private final By BOTON_LOGIN = By.id("btn-login");
    private final By MENSAJE_ALERTA = By.id("mensaje");

    public void ingresarDatos(String usuario, String clave) {
        $(CAMPO_USUARIO).type(usuario);
        $(CAMPO_CLAVE).type(clave);
    }

    public void clickIngresar() {
        $(BOTON_LOGIN).click();
    }

    public String obtenerTextoMensaje() {
        return $(MENSAJE_ALERTA).getText();
    }
}