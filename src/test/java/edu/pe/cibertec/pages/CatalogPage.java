package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CatalogPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public CatalogPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    private WebElement getProductListTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//android.widget.TextView[@text='Productos']")
        ));
    }

    private WebElement getSearchField() {
        return wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.EditText\").instance(0)"
                )
        ));
    }

    private WebElement getCategoryFilter(String category) {
        return wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.widget.TextView[@text='" + category + "']")
        ));
    }

    public boolean isCatalogDisplayed() {
        try {
            return getProductListTitle().isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void searchProduct(String productName) {
        // Sin click() — igual que el campo de contraseña,
        // para evitar que aparezca el panel de stylus del emulador
        WebElement field = getSearchField();
        field.sendKeys(productName);
        try { Thread.sleep(1500); } catch (InterruptedException ignored) {}
    }

    public void filterByCategory(String category) {
        getCategoryFilter(category).click();
    }

    public boolean areSearchResultsContaining(String keyword) {
        try {
            // Espera a que Compose re-renderice la lista filtrada
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    AppiumBy.xpath(
                            "//android.widget.TextView[contains(@text, '" + keyword + "')]"
                    )
            ));
            // Re-busca para evitar StaleElementReferenceException
            List<WebElement> results = driver.findElements(
                    AppiumBy.xpath(
                            "//android.widget.TextView[contains(@text, '" + keyword + "')]"
                    )
            );
            return !results.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isCategoryFilterActive(String category) {
        try {
            WebElement chip = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    AppiumBy.xpath("//android.widget.TextView[@text='" + category + "']")
            ));
            return chip.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
