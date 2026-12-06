package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory6;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserStory6Test {
    private WebDriver driver;
    private UserStory6 story6;

    @BeforeEach
    public void configurar() {
        ChromeOptions opts = new ChromeOptions();
        opts.addArguments("--no-sandbox", "--disable-dev-shm-usage", "--remote-allow-origins=*");
        if (new File("/usr/bin/google-chrome").exists()) {
            opts.setBinary("/usr/bin/google-chrome");
        }
        driver = new ChromeDriver(opts);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
        story6 = new UserStory6(driver);
    }

    @AfterEach
    public void fechar() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void validarAcessoCriarTorneio() throws InterruptedException {
        story6.abrirLobby();
        Thread.sleep(1000);
        story6.acederCriarTorneio();
        Thread.sleep(1000);
        assertTrue(story6.paginaTorneioAberta());
    }
}
