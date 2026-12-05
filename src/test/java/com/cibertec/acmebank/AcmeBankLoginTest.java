package com.cibertec.acmebank;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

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

    @Test
    void shouldOpenLocalLoginPage() {
        assertEquals("ACME Bank - Login", driver.getTitle());
    }
}
