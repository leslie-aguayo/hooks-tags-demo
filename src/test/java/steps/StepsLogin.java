package steps;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static org.junit.Assert.assertTrue;

public class StepsLogin {

    WebDriver driver = Hooks.getDriver();

    @Given("el usuario está en la página de login")
    public void usuarioEnLogin() {
        System.out.println("[Step] Navegando a la página de login...");
        driver.get("https://the-internet.herokuapp.com/login");
    }

    @When("ingresa {string} y {string}")
    public void ingresarCredenciales(String usuario, String pass) {
        System.out.println("Ingresando credenciales: " + usuario + " / " + pass);
        driver.findElement(By.id("username")).sendKeys(usuario);
        driver.findElement(By.id("password")).sendKeys(pass);
        driver.findElement(By.cssSelector("button.radius")).click();
    }

    @Then("se muestra la pantalla principal")
    public void verificarPantallaPrincipal() {
        System.out.println("Validando pantalla principal...");
        WebElement mensajeBienvenida = driver.findElement(By.id("flash"));
        assertTrue(mensajeBienvenida.isDisplayed());
    }
}
