package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object para a US12 (Consulta do registo de alteracoes e novidades da plataforma).
 */
public class UserStory12 {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By gdprAccept = By.cssSelector("button.fc-cta-consent, button[aria-label='Consent']");
    private final By changelogLink = By.cssSelector("a[href='/en/changelog']");

    public UserStory12(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a pagina do Battleship.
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
     * Navega para o historico de alteracoes (changelog).
     */
    public void abrirChangelog() {
        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(changelogLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);
        wait.until(ExpectedConditions.urlContains("/changelog"));
    }

    /**
     * Verifica se a pagina de changelog esta aberta.
     *
     * @return true se o URL contiver /changelog
     */
    public boolean changelogAberto() {
        return driver.getCurrentUrl().contains("/changelog");
    }
}
