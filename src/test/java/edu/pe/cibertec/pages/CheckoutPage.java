package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public CheckoutPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    // ── LOCALIZADORES ──

    private WebElement getCheckoutButton() {
        return wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"Proceder al Pago\")"
                )
        ));
    }

    private WebElement getAddressField() {
        return wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.EditText\").instance(0)"
                )
        ));
    }

    private WebElement getCityField() {
        return wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.EditText\").instance(1)"
                )
        ));
    }

    private WebElement getPostalCodeField() {
        return wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.EditText\").instance(2)"
                )
        ));
    }

    private WebElement getContraentregaOption() {
        return wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"Contraentrega\")"
                )
        ));
    }

    private WebElement getConfirmButton() {
        return wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().text(\"Confirmar Compra\"))"
                )
        ));
    }

    private WebElement getSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//android.widget.TextView[@text='¡Pedido Confirmado!']")
        ));
    }

    private WebElement getEmptyCartMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//android.widget.TextView[@text='Tu carrito está vacío']")
        ));
    }

    private WebElement getCheckoutError() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//android.widget.TextView[@text='La dirección es requerida']")
        ));
    }

    // ── ACCIONES ──

    public void clickProceedToCheckout() {
        getCheckoutButton().click();
    }

    /**
     * Llena dirección, ciudad y código postal sin click() previo
     * para evitar el panel de stylus del emulador.
     * Selecciona Contraentrega como pago (no requiere datos de tarjeta).
     */
    public void enterShippingAddress(String address) {
        WebElement addr = getAddressField();
        addr.clear();
        addr.sendKeys(address);
        driver.hideKeyboard();

        WebElement city = getCityField();
        city.clear();
        city.sendKeys("Lima");
        driver.hideKeyboard();

        WebElement postal = getPostalCodeField();
        postal.clear();
        postal.sendKeys("15001");
        driver.hideKeyboard();

        // Seleccionar Contraentrega para evitar validaciones de tarjeta
        getContraentregaOption().click();
    }

    /**
     * Limpia todos los campos de dirección.
     * Usado en el escenario "sin dirección" porque el perfil pre-llena la dirección.
     */
    public void clearShippingAddress() {
        WebElement addr = getAddressField();
        addr.clear();
        driver.hideKeyboard();
    }

    public void clickConfirmOrder() {
        getConfirmButton().click();
    }

    public boolean isSuccessMessageDisplayed() {
        try {
            return getSuccessMessage().isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isEmptyCartMessageDisplayed() {
        try {
            return getEmptyCartMessage().isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isAddressErrorDisplayed() {
        try {
            return getCheckoutError().isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
