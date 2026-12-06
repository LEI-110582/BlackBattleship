package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory11;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserStory11Test {
    private WebDriver driver;
    private UserStory11 us11;

    @BeforeEach
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--disable-dev-shm-usage", "--remote-allow-origins=*");
        if (new File("/usr/bin/google-chrome").exists()) {
            options.setBinary("/usr/bin/google-chrome");
        }
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
        us11 = new UserStory11(driver);
    }

    @AfterEach
    public void cleanup() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testarPaginaRanking() throws InterruptedException {
        us11.irParaBattleship();
        Thread.sleep(1000);
        us11.abrirPaginaRanka();
        Thread.sleep(1000);
        assertTrue(us11.paginaRankaAberta());
    }
}
