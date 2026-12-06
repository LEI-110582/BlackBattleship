package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object para a US10 (Consulta da lista de torneios do jogador).
 */
public class UserStory10 {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By gdprAccept = By.cssSelector("button.fc-cta-consent, button[aria-label='Consent']");
    private final By myTournamentsLink = By.cssSelector("a[href='/en/t/my-tournaments']");

    public UserStory10(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a pagina do Battleship e fecha o popup de cookies.
     */
    public void irParaBattleship() {
        driver.get("https://papergames.io/en/battleship");
        try {
            WebElement btn = new WebDriverWait(driver, Duration.ofSeconds(4))
                    .until(ExpectedConditions.elementToBeClickable(gdprAccept));
            btn.click();
        } catch (Exception ignored) {
        }
    }

    /**
     * Abre a vista de torneios do utilizador.
     */
    public void abrirMeusTorneios() {
        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(myTournamentsLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);
        wait.until(ExpectedConditions.urlContains("my-tournaments"));
    }

    /**
     * Verifica se a pagina de torneios pessoais carregou.
     *
     * @return true se o URL contiver my-tournaments
     */
    public boolean estaNosMeusTorneios() {
        return driver.getCurrentUrl().contains("my-tournaments");
    }
}
