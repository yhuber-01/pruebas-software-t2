package pe.edu.cibertec;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.nio.file.Paths;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LoginAcmeBankTest {

    private WebDriver driver;

    @BeforeEach
    void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        String url = Paths.get("src/test/resources/login_acmebank.html").toUri().toString();
        driver.get(url);
    }

    @Test
    void escenario1_loginExitoso() {
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("12345");
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();
        assertEquals("Bienvenido, admin", mensaje);
    }

    @Test
    void escenario2_credencialesInvalidas() {
        driver.findElement(By.id("username")).sendKeys("usuarioFEIK");
        driver.findElement(By.id("password")).sendKeys("claveMal");
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();
        assertEquals("Credenciales inválidas", mensaje);
    }

    @Test
    void escenario3_camposVacios() {
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();
        assertEquals("Todos los campos son obligatorios", mensaje);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
