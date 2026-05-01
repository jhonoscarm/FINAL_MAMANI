package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.HomePage;
import edu.pe.cibertec.pages.LoginPage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.Given;
import org.junit.jupiter.api.Assertions;

public class SharedSteps {

    @Given("que el usuario esta logueado en la aplicacion")
    public void queElUsuarioEstaLogueadoEnLaAplicacion() {
        AndroidDriver driver = AppiumConfig.getDriver();
        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);
        loginPage.login("admin@test.com", "123456");
        boolean enHome = homePage.isHomePageDisplayed();
        Assertions.assertTrue(enHome,
                "ERROR: El login falló, no se llegó a la pantalla principal.");
    }
}
