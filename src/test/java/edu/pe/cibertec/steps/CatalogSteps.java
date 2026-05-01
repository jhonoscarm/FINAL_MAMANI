package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.CatalogPage;
import edu.pe.cibertec.pages.HomePage;
import edu.pe.cibertec.pages.LoginPage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class CatalogSteps {

    private AndroidDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;
    private CatalogPage catalogPage;

    // ── HOOKS ──────────────────────────────────────────────────────

    @Before("@catalogo")
    public void setUp() {
        driver     = AppiumConfig.getDriver();
        loginPage  = new LoginPage(driver);
        homePage   = new HomePage(driver);
        catalogPage = new CatalogPage(driver);
    }

    @After("@catalogo")
    public void tearDown() {
        AppiumConfig.quitDriver();
        driver      = null;
        loginPage   = null;
        homePage    = null;
        catalogPage = null;
    }

    // ── STEPS ──────────────────────────────────────────────────────

    @When("navega al catalogo de productos")
    public void navegaAlCatalogoDeProductos() {
        // La pantalla principal ya es el catálogo en esta app
        boolean catalogoVisible = catalogPage.isCatalogDisplayed();
        Assertions.assertTrue(catalogoVisible,
                "ERROR: El catálogo de productos no está visible.");
    }

    @Then("deberia ver la lista de productos disponibles")
    public void deberiaVerLaListaDeProductosDisponibles() {
        // Assert: el título "Productos" está en pantalla
        boolean listaVisible = catalogPage.isCatalogDisplayed();
        Assertions.assertTrue(listaVisible,
                "ERROR: La lista de productos no se muestra correctamente.");
    }

    @Given("que el usuario esta en el catalogo")
    public void queElUsuarioEstaEnElCatalogo() {
        // Arrange: login y verificar que estamos en el catálogo
        loginPage.login("admin@test.com", "123456");

        boolean enCatalogo = catalogPage.isCatalogDisplayed();
        Assertions.assertTrue(enCatalogo,
                "ERROR: No se pudo acceder al catálogo.");
    }

    @When("busca el producto {string}")
    public void buscaElProducto(String productName) {
        // Act: escribir en la barra de búsqueda
        catalogPage.searchProduct(productName);
    }

    @Then("deberia ver productos que contengan {string}")
    public void deberiaVerProductosQueContengan(String keyword) {
        // Assert: al menos un resultado visible contiene la palabra clave
        boolean resultadosVisibles = catalogPage.areSearchResultsContaining(keyword);
        Assertions.assertTrue(resultadosVisibles,
                "ERROR: No se encontraron productos que contengan: " + keyword);
    }

    @When("filtra los productos por la categoria {string}")
    public void filtraLosProductosPorLaCategoria(String category) {
        // Act: clic en el chip / botón de la categoría
        catalogPage.filterByCategory(category);
    }

    @Then("deberia ver solo productos de la categoria {string}")
    public void deberiaVerSoloProductosDeLaCategoria(String category) {
        // Assert: el filtro de categoría está activo y visible
        boolean filtroActivo = catalogPage.isCategoryFilterActive(category);
        Assertions.assertTrue(filtroActivo,
                "ERROR: El filtro de categoría '" + category + "' no está activo.");
    }
}
