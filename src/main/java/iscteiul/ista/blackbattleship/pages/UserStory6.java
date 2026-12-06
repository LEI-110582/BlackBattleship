package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object referente a US06 (Acesso a criacao de torneios de Battleship).
 */
public class UserStory6 {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By consentBtn = By.cssSelector("button.fc-cta-consent, button[aria-label='Consent']");
    private final By createTournamentLink = By.cssSelector("a[href*='create-tournament']");

    public UserStory6(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a pagina inicial do Battleship.
     */
    public void abrirLobby() {
        driver.get("https://papergames.io/en/battleship");
        try {
            WebElement el = new WebDriverWait(driver, Duration.ofSeconds(4))
                    .until(ExpectedConditions.elementToBeClickable(consentBtn));
            el.click();
        } catch (Exception ignored) {
        }
    }

    /**
     * Navega para o formulario de criacao de torneios.
     */
    public void acederCriarTorneio() {
        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(createTournamentLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);
    }

    /**
     * Verifica se a rota de criacao de torneio foi aberta.
     *
     * @return true se o URL contiver create-tournament
     */
    public boolean paginaTorneioAberta() {
        wait.until(ExpectedConditions.urlContains("create-tournament"));
        return driver.getCurrentUrl().contains("create-tournament");
    }
}
