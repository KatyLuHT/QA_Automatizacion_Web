package steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.StorePage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StoreSteps {

    WebDriver driver;
    StorePage store;

    @Given("estoy en la página de la tienda")
    public void abrirPagina() {

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        store = new StorePage(driver);
        store.abrirPagina();
    }

    @When("doy click en la opción iniciar sesión")
    public void clickLogin() {

        store.clickLogin();
    }

    @And("doy click en el link \"Cree una aquí\"")
    public void clickCrearCuenta() {

        store.clickCrearCuenta();

    }

    @And("lleno los campos del formulario para el registro")
    public void llenarFormulario() {

        store.registrarUsuarioNuevo();
    }

    @And("doy click en el botón guardar")
    public void clickGuardar() {

        store.clickGuardarRegistro();
    }

    @Then("debería visualizar mi usuario logeado en la pantalla")
    public void validarUsuarioLogeado() {

        store.validarUsuarioLogeado();
    }

}