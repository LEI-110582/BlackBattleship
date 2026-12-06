package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object referente a US08 (Navegacao entre jogos no menu lateral e regresso ao Battleship).
 */
public class UserStory8 {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By consentBtn = By.cssSelector("button.fc-cta-consent, button[aria-label='Consent']");
    private final By chessNav = By.cssSelector("a[href='/en/chess']");
    private final By battleshipNav = By.cssSelector("a[href='/en/battleship']");

    public UserStory8(WebDriver driver) {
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
     * Alterna para a pagina de Xadrez e regressa ao Battleship.
     */
    public void navegarEntreJogos() {
        WebElement chess = wait.until(ExpectedConditions.presenceOfElementLocated(chessNav));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", chess);
        wait.until(ExpectedConditions.urlContains("/chess"));

        WebElement bs = wait.until(ExpectedConditions.presenceOfElementLocated(battleshipNav));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", bs);
        wait.until(ExpectedConditions.urlContains("/battleship"));
    }

    /**
     * Confirma que o utilizador regressou a pagina de Batalha Naval.
     *
     * @return true se o URL terminar em /battleship
     */
    public boolean noBattleship() {
        return driver.getCurrentUrl().contains("/battleship");
    }
}
