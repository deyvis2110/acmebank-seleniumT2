package com.cibertec.acmebank;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.nio.file.Path;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AcmeBankLoginTest {

    private WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        String loginPage = Path.of(
                "src",
                "test",
                "resources",
                "login_acmebank.html"
        ).toAbsolutePath().toUri().toString();

        driver.get(loginPage);
    }

    @AfterEach
    void tearDown(){
        driver.quit();
    }

    @Test
    void shouldOpenLocalLoginPage() {
        assertEquals("ACME Bank - Login", driver.getTitle());
    }

    @Test
    void shouldLoginSuccessfullyWithValidCredentials() {
        WebElement username = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.id("loginBtn"));

        username.sendKeys("admin");
        password.sendKeys("12345");
        loginButton.click();

        WebElement message = driver.findElement(By.id("mensaje"));

        assertEquals("Bienvenido, admin", message.getText());
    }

    @Test
    void shouldShowErrorWithInvalidCredentials() {
        WebElement username = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.id("loginBtn"));

        username.sendKeys("usuarioIncorrecto");
        password.sendKeys("claveIncorrecta");
        loginButton.click();

        WebElement message = driver.findElement(By.id("mensaje"));

        assertEquals("Credenciales inválidas", message.getText());
    }

    @Test
    void shouldShowErrorWhenFieldsAreEmpty() {
        WebElement loginButton = driver.findElement(By.id("loginBtn"));

        loginButton.click();

        WebElement message = driver.findElement(By.id("mensaje"));

        assertEquals("Todos los campos son obligatorios", message.getText());
    }
}
