package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object para a US02 (Abertura de definicoes e selecao de idioma).
 */
public class UserStory2 {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By settingsButton = By.cssSelector("app-settings-menu button");
    private final By overlayPane = By.cssSelector(".cdk-overlay-pane");

    public UserStory2(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a pagina principal do jogo.
     */
    public void abrirPagina() {
        driver.get("https://papergames.io/en/battleship");
    }

    /**
     * Clica no botao de definicoes no cabecalho.
     */
    public void abrirDefinicoes() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(settingsButton));
        btn.click();
    }

    /**
     * Verifica se o painel de opcoes/idioma ficou visivel.
     *
     * @return true se o overlay estiver apresentado
     */
    public boolean painelDefinicoesVisivel() {
        WebElement pane = wait.until(ExpectedConditions.visibilityOfElementLocated(overlayPane));
        return pane.isDisplayed();
    }
}
