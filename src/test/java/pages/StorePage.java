package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class StorePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public StorePage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    private final By btnIniciarSesion = By.linkText("Iniciar sesión");

    private final By inputNombre = By.id("field-firstname");
    private final By inputApellido = By.id("field-lastname");
    private final By inputEmail = By.id("field-email");
    private final By inputPassword = By.id("field-password");

    private final By btnGuardarRegistro = By.cssSelector("button[type='submit']");

    // Checkboxes
    private final By checkboxTerms = By.name("psgdpr");
    private final By checkboxPrivacy = By.name("customer_privacy");

    // Validación login
    private final By usuarioLogeado = By.linkText("Cerrar sesión");

    public void abrirPagina(){
        driver.get("https://qalab.bensg.com/store");
    }

    public void clickLogin(){
        wait.until(ExpectedConditions.elementToBeClickable(btnIniciarSesion)).click();
    }

    public void clickCrearCuenta(){
        By crearCuenta = By.cssSelector("[data-link-action='display-register-form']");
        wait.until(ExpectedConditions.elementToBeClickable(crearCuenta)).click();
    }

    public void registrarUsuarioNuevo() {

        String email = "qatest_" + System.currentTimeMillis() + "@mail.com";
        String pass = "Automation@2026QA!";

        wait.until(ExpectedConditions.visibilityOfElementLocated(inputNombre)).sendKeys("Katy");
        driver.findElement(inputApellido).sendKeys("Huamani");
        driver.findElement(inputEmail).sendKeys(email);

        WebElement password = wait.until(
                ExpectedConditions.visibilityOfElementLocated(inputPassword)
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", password);
        password.click();
        password.clear();
        password.sendKeys(pass);

        // Verifica si realmente se escribió; si no, usa JS como respaldo
        String valorPassword = password.getAttribute("value");
        if (valorPassword == null || valorPassword.isEmpty()) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].value=arguments[1];", password, pass);
            ((JavascriptExecutor) driver).executeScript("arguments[0].dispatchEvent(new Event('input', {bubbles:true}));", password);
            ((JavascriptExecutor) driver).executeScript("arguments[0].dispatchEvent(new Event('change', {bubbles:true}));", password);
        }

        // ----- CHECKBOXES -----
        WebElement checkTerms = wait.until(ExpectedConditions.presenceOfElementLocated(checkboxTerms));
        WebElement checkPrivacy = wait.until(ExpectedConditions.presenceOfElementLocated(checkboxPrivacy));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", checkTerms);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", checkTerms);
        js.executeScript("arguments[0].click();", checkPrivacy);
    }
    public void clickGuardarRegistro(){
        wait.until(ExpectedConditions.elementToBeClickable(btnGuardarRegistro)).click();
    }

    public void validarUsuarioLogeado(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(usuarioLogeado));
    }
}