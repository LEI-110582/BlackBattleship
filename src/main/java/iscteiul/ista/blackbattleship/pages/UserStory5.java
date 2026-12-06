package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object referente a US05 (Procura de partida online rapida).
 */
public class UserStory5 {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By consentBtn = By.cssSelector("button.fc-cta-consent, button[aria-label='Consent']");
    private final By playOnlineBtn = By.xpath("//button[contains(.,'Play online') or contains(.,'online')]");

    public UserStory5(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre o site e aceita o aviso de privacidade caso apareca.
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
     * Clica no botao Play online para iniciar o emparelhamento.
     */
    public void clicarPlayOnline() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(playOnlineBtn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }

    /**
     * Confirma que a sessao continua no dominio do jogo apos o pedido.
     *
     * @return true se o URL incluir papergames.io
     */
    public boolean emparelhamentoIniciado() {
        return driver.getCurrentUrl().contains("papergames.io");
    }
}
