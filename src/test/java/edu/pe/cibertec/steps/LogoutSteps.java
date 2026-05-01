package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.HomePage;
import edu.pe.cibertec.pages.LoginPage;
import edu.pe.cibertec.pages.ProfilePage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class LogoutSteps {

    private AndroidDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;
    private ProfilePage profilePage;

    // ── HOOKS ──────────────────────────────────────────────────────

    @Before("@logout")
    public void setUp() {
        driver      = AppiumConfig.getDriver();
        loginPage   = new LoginPage(driver);
        homePage    = new HomePage(driver);
        profilePage = new ProfilePage(driver);
    }

    @After("@logout")
    public void tearDown() {
        AppiumConfig.quitDriver();
        driver      = null;
        loginPage   = null;
        homePage    = null;
        profilePage = null;
    }



    @When("hace clic en el menu de usuario")
    public void haceClicEnElMenuDeUsuario() {
        // Act: navegar a la pestaña de perfil
        profilePage.clickProfileTab();

        // Assert: el botón de logout debe ser visible en el perfil
        boolean logoutVisible = profilePage.isLogoutButtonVisible();
        Assertions.assertTrue(logoutVisible,
                "ERROR: El botón de cerrar sesión no está visible en el perfil.");
    }

    @And("hace clic en cerrar sesion")
    public void haceClicEnCerrarSesion() {
        // Act: hacer clic en cerrar sesión
        profilePage.clickLogout();
    }

    @Then("deberia regresar a la pantalla de login")
    public void deberiaRegresarALaPantallaDeLogin() {
        // Assert: verificar que se volvió a la pantalla de login
        boolean enLogin = profilePage.isLoginScreenDisplayed();
        Assertions.assertTrue(enLogin,
                "ERROR: No se regresó a la pantalla de login después del logout.");
    }
}
