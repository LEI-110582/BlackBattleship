package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object referente a US07 (Consulta das regras e guias de jogo).
 */
public class UserStory7 {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By consentBtn = By.cssSelector("button.fc-cta-consent, button[aria-label='Consent']");
    private final By guideLink = By.cssSelector("a[href*='game-guides']");

    public UserStory7(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a pagina do Battleship.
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
     * Obtém o endereco do guia de regras na barra lateral e valida disponibilidade.
     *
     * @return URL do guia de regras
     */
    public String obterLinkRegras() {
        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(guideLink));
        return link.getAttribute("href");
    }
}
