package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public LoginPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // ── LOCALIZADORES ──

    private WebElement getEmailField() {
        return wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.EditText\").instance(0)"
                )
        ));
    }

    private WebElement getPasswordField() {
        return wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.EditText\").instance(1)"
                )
        ));
    }

    /** Busca el botón por su texto exacto, ignorando el ícono del ojito */
    private WebElement getLoginButton() {
        return wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"Iniciar Sesión\")"
                )
        ));
    }

    // ── ACCIONES ──

    public void enterEmail(String email) {
        WebElement field = getEmailField();
        field.clear();
        field.sendKeys(email);
        driver.hideKeyboard();
    }

    public void enterPassword(String password) {
        // Sin click() previo para evitar activar el ojito
        WebElement field = getPasswordField();
        field.sendKeys(password);
        driver.hideKeyboard();
    }

    public void clickLoginButton() {
        getLoginButton().click();
    }

    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }

    /** Verifica que aparece un mensaje de error tras un login fallido. */
    public boolean isErrorMessageDisplayed() {
        try {
            WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().textContains(\"Credenciales\")"
                    )
            ));
            return errorMsg.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
