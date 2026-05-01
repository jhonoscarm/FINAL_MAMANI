package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProfilePage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public ProfilePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    // ── LOCALIZADORES ──

    private WebElement getProfileTab() {
        return wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.widget.TextView[@text='Perfil']")
        ));
    }

    /**
     * Ícono de logout (flecha →) en la esquina superior derecha.
     * content-desc = "Cerrar sesión" según el source de la app.
     */
    private WebElement getLogoutIcon() {
        return wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//*[@content-desc='Cerrar sesión']")
        ));
    }

    /** Botón "Sí, cerrar sesión" en el diálogo de confirmación */
    private WebElement getConfirmLogoutButton() {
        return wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"Sí, cerrar sesión\")"
                )
        ));
    }

    /** Campo email en la pantalla de login — confirma que se hizo logout */
    private WebElement getLoginEmailField() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.EditText\").instance(0)"
                )
        ));
    }

    /** Nombre o email del usuario visible en la cabecera del perfil */
    private WebElement getUsernameText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.TextView\").instance(1)"
                )
        ));
    }

    // ── ACCIONES ──

    public void clickProfileTab() {
        getProfileTab().click();
    }

    /**
     * Hace clic en el ícono de logout y luego confirma el diálogo.
     */
    public void clickLogout() {
        getLogoutIcon().click();
        getConfirmLogoutButton().click();
    }

    public boolean isLogoutButtonVisible() {
        try {
            return getLogoutIcon().isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /** Devuelve el nombre/email del usuario mostrado en la pantalla de perfil. */
    public String getCurrentUsername() {
        try {
            return getUsernameText().getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isLoginScreenDisplayed() {
        try {
            return getLoginEmailField().isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
