package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object para a US11 (Consulta das regras de classificacao Ranka).
 */
public class UserStory11 {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By gdprAccept = By.cssSelector("button.fc-cta-consent, button[aria-label='Consent']");
    private final By rankaLink = By.cssSelector("a[href='/en/blog/ranka']");

    public UserStory11(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Carrega a pagina principal do jogo.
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
     * Abre o artigo sobre o sistema de ranking Ranka.
     */
    public void abrirPaginaRanka() {
        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(rankaLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);
        wait.until(ExpectedConditions.urlContains("/blog/ranka"));
    }

    /**
     * Confirma que a pagina de detalhes do ranking foi aberta.
     *
     * @return true se o URL contiver /blog/ranka
     */
    public boolean paginaRankaAberta() {
        return driver.getCurrentUrl().contains("/blog/ranka");
    }
}
