package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory3;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserStory3Test {
    private WebDriver driver;
    private UserStory3 page;

    @BeforeEach
    public void iniciar() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--disable-dev-shm-usage", "--remote-allow-origins=*");
        if (new File("/usr/bin/google-chrome").exists()) {
            options.setBinary("/usr/bin/google-chrome");
        }
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
        page = new UserStory3(driver);
    }

    @AfterEach
    public void terminar() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testarSalaPrivadaAmigo() throws InterruptedException {
        page.abrirPagina();
        Thread.sleep(1000);
        page.selecionarJogarComAmigo();
        Thread.sleep(1000);
        assertTrue(page.modoAmigoAtivo());
    }
}
