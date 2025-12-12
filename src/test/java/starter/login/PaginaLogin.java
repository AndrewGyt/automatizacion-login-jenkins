package starter.login;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class PaginaLogin extends PageObject {

    // Selectores actualizados segun el nuevo HTML
    private final By CAMPO_USUARIO = By.id("usuario");
    private final By CAMPO_CLAVE = By.id("password");
    private final By BOTON_LOGIN = By.id("btn-login");
    private final By MENSAJE_ALERTA = By.id("mensaje");
    
    // Nuevos elementos
    private final By AREA_BIENVENIDA = By.id("welcome-area");
    private final By BOTON_LOGOUT = By.id("btn-logout");
    private final By FORMULARIO_LOGIN = By.id("login-form");

    public void ingresarDatos(String usuario, String clave) {
        $(CAMPO_USUARIO).type(usuario);
        $(CAMPO_CLAVE).type(clave);
    }

    public void clickIngresar() {
        $(BOTON_LOGIN).click();
    }

    public void clickLogout() {
        $(BOTON_LOGOUT).click();
    }

    public String obtenerTextoMensaje() {
        return $(MENSAJE_ALERTA).getText();
    }

    // Validamos si un elemento es visible
    public boolean esVisibleBienvenida() {
        return $(AREA_BIENVENIDA).isVisible();
    }

    public boolean esVisibleFormularioLogin() {
        return $(FORMULARIO_LOGIN).isVisible();
    }
}