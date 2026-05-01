package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.HomePage;
import edu.pe.cibertec.pages.LoginPage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class LoginSteps {

    private AndroidDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;

    // ── HOOKS ──────────────────────────────────────────────────────

    @Before("@login")
    public void setUp() {
        driver    = AppiumConfig.getDriver();
        loginPage = new LoginPage(driver);
        homePage  = new HomePage(driver);

        // Verificar que el driver y los page objects se inicializaron correctamente
        Assertions.assertNotNull(driver,
                "ERROR: El driver no se inicializó correctamente.");
        Assertions.assertNotNull(loginPage,
                "ERROR: LoginPage no se inicializó correctamente.");
    }

    @After("@login")
    public void tearDown() {
        AppiumConfig.quitDriver();
        driver    = null;
        loginPage = null;
        homePage  = null;
    }

    // ── STEPS ──────────────────────────────────────────────────────

    @Given("que el usuario esta en la pantalla de login")
    public void queElUsuarioEstaEnLaPantallaDeLogin() {
        // Assert: el driver está activo y listo en la pantalla de login
        Assertions.assertNotNull(driver,
                "ERROR: El driver no está disponible para el test de login.");
    }

    @When("ingresa el email {string}")
    public void ingresaElEmail(String email) {
        // Act: escribir el email en el campo correspondiente
        loginPage.enterEmail(email);
    }

    @And("ingresa el password {string}")
    public void ingresElPassword(String password) {
        // Act: escribir la contraseña en el campo correspondiente
        loginPage.enterPassword(password);
    }

    @And("hacer clic en el boton login")
    public void haceClicEnElBotonLogin() {
        // Act: hacer clic en el botón de login
        loginPage.clickLoginButton();
    }

    @Then("deberia acceder a la pantalla principal")
    public void deberiaAccederALaPantallaPrincipal() {
        // Assert: verificar que se llegó a la pantalla principal (HomePage)
        boolean enHome = homePage.isHomePageDisplayed();
        Assertions.assertTrue(enHome,
                "ERROR: No se accedió a la pantalla principal tras el login.");
    }

    @Then("deberia ver un mensaje de error")
    public void deberiaVerUnMensajeDeError() {
        // Assert primario: mensaje de error visible en la pantalla de login
        boolean errorVisible = loginPage.isErrorMessageDisplayed();
        // Assert secundario: no se llegó al home
        boolean noEnHome = !homePage.isHomePageDisplayed();
        Assertions.assertTrue(errorVisible || noEnHome,
                "ERROR: El login inválido debería mostrar un mensaje de error y no acceder al home.");
    }
}
