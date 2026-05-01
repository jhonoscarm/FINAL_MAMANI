package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.CartPage;
import edu.pe.cibertec.pages.CheckoutPage;
import edu.pe.cibertec.pages.HomePage;
import edu.pe.cibertec.pages.LoginPage;
import edu.pe.cibertec.pages.ProductDetailPage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class CheckoutSteps {

    private AndroidDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;
    private ProductDetailPage productDetailPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    // ── HOOKS ──────────────────────────────────────────────────────

    @Before("@checkout")
    public void setUp() {
        driver            = AppiumConfig.getDriver();
        loginPage         = new LoginPage(driver);
        homePage          = new HomePage(driver);
        productDetailPage = new ProductDetailPage(driver);
        cartPage          = new CartPage(driver);
        checkoutPage      = new CheckoutPage(driver);
    }

    @After("@checkout")
    public void tearDown() {
        AppiumConfig.quitDriver();
        driver            = null;
        loginPage         = null;
        homePage          = null;
        productDetailPage = null;
        cartPage          = null;
        checkoutPage      = null;
    }

    // ── STEPS ──────────────────────────────────────────────────────

    @Given("que el usuario tiene productos en el carrito")
    public void queElUsuarioTieneProductosEnElCarrito() {
        // Arrange: login + agregar un producto al carrito
        loginPage.login("admin@test.com", "123456");

        boolean enHome = homePage.isHomePageDisplayed();
        Assertions.assertTrue(enHome, "ERROR: No se llegó a la pantalla principal.");

        // Seleccionar el primer producto disponible
        homePage.clickProduct("Laptop HP Pavilion");
        productDetailPage.ClickAddToCart();

        boolean productoAgregado = productDetailPage.isProductAddedMessageDisplayed();
        Assertions.assertTrue(productoAgregado,
                "ERROR: El producto no fue agregado al carrito.");

        // Ir al carrito
        productDetailPage.goBack();
        homePage.clickCartTab();

        boolean carritoVisible = cartPage.isCartDisplayed();
        Assertions.assertTrue(carritoVisible, "ERROR: El carrito no está visible.");
    }

    @Given("que el usuario tiene el carrito vacio")
    public void queElUsuarioTieneElCarritoVacio() {
        // Arrange: login sin agregar productos
        loginPage.login("admin@test.com", "123456");

        boolean enHome = homePage.isHomePageDisplayed();
        Assertions.assertTrue(enHome, "ERROR: No se llegó a la pantalla principal.");

        // Ir al carrito directamente (vacío)
        homePage.clickCartTab();
    }

    @When("procede al checkout")
    public void procedeAlCheckout() {
        // Act: clic en el botón para proceder al pago
        checkoutPage.clickProceedToCheckout();
    }

    @And("ingresa los datos de envio")
    public void ingresaLosDatosDeEnvio() {
        // Act: ingresar dirección válida
        checkoutPage.enterShippingAddress("Av. Javier Prado 1234, Lima");
    }

    @And("confirma la compra")
    public void confirmaLaCompra() {
        // Act: clic en confirmar
        checkoutPage.clickConfirmOrder();
    }

    @Then("deberia ver el mensaje de compra exitosa")
    public void deberiaVerElMensajeDeCompraExitosa() {
        // Assert: mensaje de éxito visible
        boolean exito = checkoutPage.isSuccessMessageDisplayed();
        Assertions.assertTrue(exito, "ERROR: No se mostró el mensaje de compra exitosa.");
    }

    @When("intenta proceder al checkout")
    public void intentaProcederAlCheckout() {
        // El botón "Proceder al Pago" está DESHABILITADO cuando el carrito está vacío.
        // No es posible hacer clic en él — simplemente verificamos que estamos en el carrito.
        boolean carritoVisible = cartPage.isCartDisplayed();
        Assertions.assertTrue(carritoVisible, "ERROR: No se está en la pantalla del carrito.");
    }

    @Then("deberia ver mensaje de carrito vacio")
    public void deberiaVerMensajeDeCarritoVacio() {
        // Assert: mensaje de carrito vacío visible
        boolean carritoVacio = checkoutPage.isEmptyCartMessageDisplayed();
        Assertions.assertTrue(carritoVacio,
                "ERROR: No se mostró el mensaje de carrito vacío.");
    }

    @And("no ingresa la direccion de envio")
    public void noIngresaLaDireccionDeEnvio() {
        // La app pre-llena la dirección del perfil del usuario.
        // Limpiamos el campo para que la validación falle por dirección vacía.
        checkoutPage.clearShippingAddress();
    }

    @And("intenta confirmar la compra sin direccion")
    public void intentaConfirmarLaCompraSinDireccion() {
        // Act: intentar confirmar sin haber ingresado dirección
        checkoutPage.clickConfirmOrder();
    }

    @Then("deberia ver un mensaje de error de direccion requerida")
    public void deberiaVerUnMensajeDeErrorDeDireccionRequerida() {
        // Assert: mensaje de error de dirección requerida visible
        boolean errorVisible = checkoutPage.isAddressErrorDisplayed();
        Assertions.assertTrue(errorVisible,
                "ERROR: No se mostró el mensaje de dirección requerida.");
    }
}
