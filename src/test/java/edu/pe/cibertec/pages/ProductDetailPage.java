package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductDetailPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public ProductDetailPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    public boolean isProductDetailDisplayed() {
        try {
            WebElement titulo = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    AppiumBy.xpath("//android.widget.TextView[@text='Detalle del Producto']")
            ));
            return titulo.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /** Botón "Agregar al carrito" — texto real de la app */
    public void ClickAddToCart() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"Agregar al carrito\")"
                )
        ));
        btn.click();
    }

    /** Snackbar "Producto agregado al carrito" */
    public boolean isProductAddedMessageDisplayed() {
        try {
            WebElement msg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    AppiumBy.xpath("//android.widget.TextView[@text='Producto agregado al carrito']")
            ));
            return msg.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void goBack() {
        this.driver.navigate().back();
    }
}
