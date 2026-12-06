package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory7;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserStory7Test {
    private WebDriver driver;
    private UserStory7 story7;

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
        story7 = new UserStory7(driver);
    }

    @AfterEach
    public void fechar() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void validarGuiaRegras() throws InterruptedException {
        story7.abrirLobby();
        Thread.sleep(1000);
        String href = story7.obterLinkRegras();
        assertNotNull(href);
        assertTrue(href.contains("game-guides"));
    }
}
